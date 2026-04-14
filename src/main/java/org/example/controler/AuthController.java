package org.example.controler;

import jakarta.validation.Valid;
import org.example.dto.RegistroRequest;
import org.example.dto.RestablecerContraseniaRequest;
import org.example.dto.SolicitarRecuperacionRequest;
import org.example.service.RegistroService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RegistroService registroService;

    @Value("${app.public.base-url:http://libreriadigital.lan}")
    private String publicBaseUrl;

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
    public ResponseEntity<Void> verificarCorreo(@RequestParam("token") String token) {
        try {
            String mensaje = registroService.verificarCorreo(token);
            String redirect = publicBaseUrl + "/verificacion-cuenta?ok=1&mensaje=" +
                    URLEncoder.encode(mensaje, StandardCharsets.UTF_8);

            return ResponseEntity.status(302)
                    .header(HttpHeaders.LOCATION, redirect)
                    .build();

        } catch (IllegalArgumentException e) {
            String redirect = publicBaseUrl + "/verificacion-cuenta?ok=0&mensaje=" +
                    URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);

            return ResponseEntity.status(302)
                    .header(HttpHeaders.LOCATION, redirect)
                    .build();

        } catch (Exception e) {
            String redirect = publicBaseUrl + "/verificacion-cuenta?ok=0&mensaje=" +
                    URLEncoder.encode("Ocurrió un error inesperado al verificar la cuenta.", StandardCharsets.UTF_8);

            return ResponseEntity.status(302)
                    .header(HttpHeaders.LOCATION, redirect)
                    .build();
        }
    }

    @PostMapping("/recuperar-contrasena")
    public ResponseEntity<?> solicitarRecuperacion(@RequestBody SolicitarRecuperacionRequest request) {
        try {
            registroService.solicitarRecuperacion(request.getCorreo());
            return ResponseEntity.ok(Map.of(
                    "mensaje", "Si el correo existe, se envió un enlace para recuperar la contraseña."
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "mensaje", e.getMessage()
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "mensaje", "No se pudo procesar la recuperación de contraseña."
            ));
        }
    }

    @PostMapping("/restablecer-contrasena")
    public ResponseEntity<?> restablecerContrasenia(@RequestBody RestablecerContraseniaRequest request) {
        try {
            registroService.restablecerContrasenia(
                    request.getToken(),
                    request.getNuevaContrasenia()
            );
            return ResponseEntity.ok(Map.of(
                    "mensaje", "La contraseña se actualizó correctamente."
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "mensaje", e.getMessage()
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "mensaje", "No se pudo restablecer la contraseña."
            ));
        }
    }
}