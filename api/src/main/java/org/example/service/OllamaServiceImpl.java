package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.GenerarPreguntasRequest;
import org.example.dto.GenerarPreguntasResponse;
import org.example.dto.PreguntaGeneradaDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class OllamaServiceImpl implements IOllamaService {

    private final ObjectMapper mapper = new ObjectMapper();

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    @Value("${ollama.base-url:http://localhost:11434}")
    private String baseUrl;

    @Value("${ollama.default-model:llama3.1:8b}")
    private String defaultModel;

    @Override
    public GenerarPreguntasResponse generarPreguntas(GenerarPreguntasRequest req) {
        String tema = req.getTema() == null ? "" : req.getTema().trim();
        String nivel = req.getNivel() == null || req.getNivel().isBlank()
                ? "intermedio"
                : req.getNivel().trim();
        String tipo = req.getTipo() == null || req.getTipo().isBlank()
                ? "desarrollo"
                : req.getTipo().trim();
        int cantidad = req.getCantidad() == null
                ? 5
                : Math.max(1, Math.min(20, req.getCantidad()));

        String prompt = construirPrompt(tema, nivel, tipo, cantidad);

        try {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("model", defaultModel);
            body.put("prompt", prompt);
            body.put("stream", false);
            body.put("format", "json");

            String payload = mapper.writeValueAsString(body);

            HttpRequest http = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/api/generate"))
                    .timeout(Duration.ofSeconds(60))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();

            HttpResponse<String> res = client.send(http, HttpResponse.BodyHandlers.ofString());

            if (res.statusCode() >= 400) {
                GenerarPreguntasResponse out = new GenerarPreguntasResponse();
                out.setPreguntas(List.of());
                out.setRaw("Ollama HTTP " + res.statusCode() + ": " + res.body());
                return out;
            }

            Map<String, Object> json = mapper.readValue(res.body(), new TypeReference<>() {});
            String responseText = Objects.toString(json.get("response"), "");

            List<PreguntaGeneradaDto> preguntas = parsePreguntas(responseText);

            GenerarPreguntasResponse out = new GenerarPreguntasResponse();
            out.setPreguntas(preguntas);
            out.setRaw(preguntas.isEmpty() ? responseText : null);
            return out;

        } catch (Exception e) {
            GenerarPreguntasResponse out = new GenerarPreguntasResponse();
            out.setPreguntas(List.of());
            out.setRaw("Error: " + e.getMessage());
            return out;
        }
    }

    private String construirPrompt(String tema, String nivel, String tipo, int cantidad) {
        return """
            Genera preguntas académicas con su respuesta, SIN opciones.
            Deben ser claras, correctas y útiles para estudiar.

            Tema: %s
            Nivel: %s
            Tipo: %s
            Cantidad: %d

            Devuelve ÚNICAMENTE un JSON válido, sin markdown, sin explicación, sin texto extra, con esta estructura EXACTA:

            {
              "preguntas": [
                {
                  "numero": 1,
                  "tipo": "%s",
                  "enunciado": "Pregunta aquí",
                  "respuesta": "Respuesta aquí"
                }
              ]
            }

            Reglas:
            - NO incluyas opciones.
            - SIEMPRE incluye respuesta.
            - La respuesta debe ser breve, clara y correcta.
            - Genera exactamente %d preguntas.
            """.formatted(tema, nivel, tipo, cantidad, tipo, cantidad);
    }

    private List<PreguntaGeneradaDto> parsePreguntas(String txt) {
        if (txt == null) return List.of();

        String s = txt.trim();
        if (s.isEmpty()) return List.of();

        int i = s.indexOf('{');
        int j = s.lastIndexOf('}');
        if (i >= 0 && j > i) {
            s = s.substring(i, j + 1).trim();
        }

        try {
            Map<String, Object> root = mapper.readValue(s, new TypeReference<>() {});
            Object p = root.get("preguntas");

            if (!(p instanceof List<?> list)) {
                return List.of();
            }

            String again = mapper.writeValueAsString(list);
            return mapper.readValue(again, new TypeReference<List<PreguntaGeneradaDto>>() {});
        } catch (Exception e) {
            return List.of();
        }
    }
}