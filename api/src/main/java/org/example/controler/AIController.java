package org.example.controler;

import org.example.service.OllamaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIController {

    private final OllamaService ollamaService;

    public AIController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @PostMapping("/generate")
    public ResponseEntity<?> generate(@RequestBody GenerateRequest req) {
        String prompt = req.getPrompt() == null ? "" : req.getPrompt();
        String model = req.getModel();

        if (prompt.isBlank()) {
            return ResponseEntity.badRequest().body("prompt es requerido");
        }

        String out = ollamaService.generate(prompt, model);
        return ResponseEntity.ok(new GenerateResponse(out));
    }

    // DTOs para la solicitud y respuesta
    public static class GenerateRequest {
        private String prompt;
        private String model;

        public String getPrompt() { return prompt; }
        public void setPrompt(String prompt) { this.prompt = prompt; }

        public String getModel() { return model; }
        public void setModel(String model) { this.model = model; }
    }

    public static class GenerateResponse {
        private String response;

        public GenerateResponse(String response) {
            this.response = response;
        }

        public String getResponse() { return response; }
        public void setResponse(String response) { this.response = response; }
    }
}
