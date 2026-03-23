package org.example.controler;

import org.example.service.OllamaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final OllamaService ollamaService;

    public AIController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @GetMapping("/heartbeat")
    public ResponseEntity<?> heartbeat() {
        try {
            return ResponseEntity.ok(ollamaService.heartbeat());
        } catch (Exception e) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("ok", false);
            body.put("service", "ollama");
            body.put("message", "No se pudo conectar con Ollama");
            body.put("detalle", e.getMessage());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body);
        }
    }

    @PostMapping("/generate")
    public ResponseEntity<?> generate(@RequestBody GenerateRequest req) {
        String prompt = req.getPrompt() == null ? "" : req.getPrompt().trim();
        String model = req.getModel();

        if (prompt.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "mensaje", "El prompt es requerido"
            ));
        }

        try {
            String out = ollamaService.generate(prompt, model);
            return ResponseEntity.ok(new GenerateResponse(out));
        } catch (Exception e) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("mensaje", "No se pudo generar la respuesta con Ollama");
            body.put("detalle", e.getMessage());
            return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT).body(body);
        }
    }

    public static class GenerateRequest {
        private String prompt;
        private String model;

        public String getPrompt() {
            return prompt;
        }

        public void setPrompt(String prompt) {
            this.prompt = prompt;
        }

        public String getModel() {
            return model;
        }

        public void setModel(String model) {
            this.model = model;
        }
    }

    public static class GenerateResponse {
        private String response;

        public GenerateResponse(String response) {
            this.response = response;
        }

        public String getResponse() {
            return response;
        }

        public void setResponse(String response) {
            this.response = response;
        }
    }
}