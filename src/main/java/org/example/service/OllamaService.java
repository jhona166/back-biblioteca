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
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;

@Service
public class OllamaService {

    private final WebClient ollamaClient;
    private final ObjectMapper mapper = new ObjectMapper();

    @Value("${ollama.model:llama3.2:3b}")
    private String defaultModel;

    @Value("${ollama.timeout-seconds:300}")
    private int timeoutSeconds;

    @Value("${ollama.keep-alive:30m}")
    private String keepAlive;

    @Value("${ollama.temperature:0.2}")
    private double temperature;

    @Value("${ollama.num-predict:220}")
    private int numPredict;

    @Value("${ollama.num-ctx:2048}")
    private int numCtx;

    public OllamaService(
            WebClient.Builder builder,
            @Value("${ollama.base-url:http://127.0.0.1:11434}") String baseUrl
    ) {
        this.ollamaClient = builder
                .baseUrl(baseUrl)
                .build();
    }

    public Map<String, Object> heartbeat() {
        String json = ollamaClient.get()
                .uri("/api/tags")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .onStatus(HttpStatusCode::isError, cr ->
                        cr.bodyToMono(String.class)
                                .defaultIfEmpty("")
                                .flatMap(msg -> reactor.core.publisher.Mono.error(
                                        new IllegalStateException("Ollama error " + cr.statusCode() + ": " + msg)
                                )))
                .bodyToMono(String.class)
                .timeout(Duration.ofSeconds(20))
                .block();

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("ok", true);
        out.put("service", "ollama");
        out.put("message", "Conexión con Ollama correcta");
        out.put("raw", json);
        return out;
    }

    public String generate(String prompt, String model) throws TimeoutException {
        String promptLimpio = prompt == null ? "" : prompt.trim();
        if (promptLimpio.isBlank()) {
            throw new IllegalArgumentException("El prompt está vacío.");
        }

        String modelName = (model == null || model.isBlank()) ? defaultModel : model.trim();

        Map<String, Object> options = new LinkedHashMap<>();
        options.put("temperature", temperature);
        options.put("num_predict", numPredict);
        options.put("num_ctx", numCtx);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("model", modelName);
        body.put("prompt", promptLimpio);
        body.put("stream", false);
        body.put("keep_alive", keepAlive);
        body.put("options", options);

        String json;
        try {
            json = ollamaClient.post()
                    .uri("/api/generate")
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, cr ->
                            cr.bodyToMono(String.class)
                                    .defaultIfEmpty("")
                                    .flatMap(msg -> reactor.core.publisher.Mono.error(
                                            new IllegalStateException("Ollama error " + cr.statusCode() + ": " + msg)
                                    )))
                    .bodyToMono(String.class)
                    .timeout(Duration.ofSeconds(timeoutSeconds))
                    .retryWhen(Retry.backoff(1, Duration.ofMillis(500)))
                    .block();
        } catch (Exception e) {
            String msg = e.getMessage() == null ? "" : e.getMessage();

            if (msg.toLowerCase().contains("timed out") || msg.toLowerCase().contains("timeout")) {
                throw new TimeoutException("Ollama excedió el tiempo de espera.");
            }

            throw new IllegalStateException("No se pudo generar con el modelo '" + modelName + "'. Detalle: " + msg);
        }

        if (json == null || json.isBlank()) {
            return "";
        }

        try {
            JsonNode node = mapper.readTree(json);
            return node.path("response").asText("");
        } catch (Exception e) {
            throw new IllegalStateException("La respuesta de Ollama no se pudo interpretar: " + e.getMessage());
        }
    }
}