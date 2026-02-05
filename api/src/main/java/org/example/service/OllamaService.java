package org.example.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@Service
public class OllamaService {

    private final WebClient ollamaClient;
    private final ObjectMapper mapper = new ObjectMapper();

    @Value("${ollama.model:llama3.1:8b}")
    private String defaultModel;

    @Value("${ollama.timeout-seconds:120}")
    private int timeoutSeconds;

    public OllamaService(WebClient.Builder builder) {
        this.ollamaClient = builder
                .baseUrl("http://localhost:11434") // o usa baseUrl abajo si prefieres
                .build();
    }
    /**
     * Genera texto con Ollama usando /api/generate (stream:false)
     */
    public String generate(String prompt, String model) {
        String modelName = (model == null || model.isBlank()) ? defaultModel : model;

        Map<String, Object> body = Map.of(
                "model", modelName,
                "prompt", prompt,
                "stream", false,
                "keep_alive", "30m",
                "options", Map.of(
                        "temperature", 0.2,
                        "num_predict", 300,
                        "num_ctx", 4096
                )
        );

        String json = ollamaClient.post()
                .uri("/api/generate")
                .contentType(MediaType.APPLICATION_JSON)
                .headers(h -> h.setAccept(List.of(MediaType.APPLICATION_JSON)))
                .bodyValue(body)
                .retrieve()
                .onStatus(HttpStatusCode::isError, cr ->
                        cr.bodyToMono(String.class).defaultIfEmpty("")
                                .flatMap(msg -> reactor.core.publisher.Mono.error(
                                        new RuntimeException("Ollama error " + cr.statusCode() + ": " + msg)
                                ))
                )
                .bodyToMono(String.class)
                .timeout(Duration.ofSeconds(timeoutSeconds))
                .retryWhen(Retry.backoff(2, Duration.ofMillis(300)))
                .block();

        if (json == null) return "";

        try {
            JsonNode node = mapper.readTree(json);
            return node.path("response").asText("");
        } catch (Exception e) {
            return "";
        }
    }
}
