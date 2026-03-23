package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dto.PreguntaApoyoEstudianteRequest;
import org.example.dto.PreguntaApoyoEstudianteResponse;
import org.example.repository.modelo.PreguntaApoyoEstudiante;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.PreguntaApoyoEstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/estudiante/preguntas-apoyo")
public class PreguntaApoyoEstudianteController {

    private final PreguntaApoyoEstudianteService service;

    public PreguntaApoyoEstudianteController(PreguntaApoyoEstudianteService service) {
        this.service = service;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    private ResponseEntity<String> unauthorized() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No autorizado");
    }

    private ResponseEntity<String> forbid() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
    }

    @PostMapping
    public ResponseEntity<?> guardar(
            @RequestBody PreguntaApoyoEstudianteRequest request,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return unauthorized();

        try {
            if (request.getUsuarioId() == null) {
                request.setUsuarioId(au.id());
            }

            if (!au.id().equals(request.getUsuarioId()) && !au.esProfesorOAdmin()) {
                return forbid();
            }

            if (request.getTipo() == null || request.getTipo().isBlank()) {
                request.setTipo("GENERADA_IA");
            }

            PreguntaApoyoEstudiante saved = service.guardar(request);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("mensaje", "No se pudo guardar la pregunta."));
        }
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> listarPorUsuario(
            @PathVariable Integer usuarioId,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return unauthorized();

        if (!au.id().equals(usuarioId) && !au.esProfesorOAdmin()) {
            return forbid();
        }

        List<PreguntaApoyoEstudianteResponse> list = service.listarPorUsuario(usuarioId);
        return ResponseEntity.ok(list);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Integer id,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return unauthorized();

        try {
            PreguntaApoyoEstudiante pregunta = service.buscarPorId(id);

            if (!au.id().equals(pregunta.getUsuarioId()) && !au.esProfesorOAdmin()) {
                return forbid();
            }

            service.eliminar(id);
            return ResponseEntity.ok(Map.of("mensaje", "Pregunta eliminada correctamente."));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("mensaje", "No se pudo eliminar la pregunta."));
        }
    }
}