package org.example.controler;

import jakarta.validation.Valid;
import org.example.dto.RegistroRequest;
import org.example.service.RegistroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final RegistroService registroService;

    public AuthController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@Valid @RequestBody RegistroRequest request) {
        try {
            registroService.registrar(request);
            return ResponseEntity.ok(Map.of(
                    "mensaje", "Registro exitoso. Revisa tu correo para verificar tu cuenta."
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "mensaje", e.getMessage()
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "mensaje", "Error interno al registrar usuario."
            ));
        }
    }

    @GetMapping("/verificar-email")
    public ResponseEntity<String> verificarCorreo(@RequestParam("token") String token) {
        try {
            String mensaje = registroService.verificarCorreo(token);
            return ResponseEntity.ok(mensaje);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}