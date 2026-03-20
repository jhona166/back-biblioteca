package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dto.GenerarPreguntasRequest;
import org.example.dto.GenerarPreguntasResponse;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.IOllamaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ollama")
@CrossOrigin(origins = "*")
public class OllamaController {

    private final IOllamaService ollamaService;

    public OllamaController(IOllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    private boolean puedeGenerar(AuthUser au) {
        return au != null && (au.esProfesorOAdmin() || au.esEstudiante());
    }

    @PostMapping("/preguntas")
    public ResponseEntity<?> generar(@RequestBody GenerarPreguntasRequest body, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (au == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No autorizado");
        }

        if (!puedeGenerar(au)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        if (body == null || body.getTema() == null || body.getTema().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Tema requerido");
        }

        GenerarPreguntasResponse resp = ollamaService.generarPreguntas(body);
        return ResponseEntity.ok(resp);
    }
}