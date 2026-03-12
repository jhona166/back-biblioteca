package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dto.GuardarPreguntaRequest;
import org.example.dto.PreguntaBancoDto;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.IPreguntaBancoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/preguntas")
@CrossOrigin(origins = "*")
public class PreguntaBancoController {

    private final IPreguntaBancoService service;

    public PreguntaBancoController(IPreguntaBancoService service) {
        this.service = service;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    private boolean esAdmin(AuthUser au) {
        return au != null && "ADMIN".equalsIgnoreCase(au.rolNorm());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody GuardarPreguntaRequest body, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!au.esProfesorOAdmin()) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        try {
            PreguntaBancoDto saved = service.crear(au.id(), body);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @RequestBody GuardarPreguntaRequest body,
                                        HttpServletRequest req) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!au.esProfesorOAdmin()) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        try {
            PreguntaBancoDto updated = service.actualizar(au.id(), esAdmin(au), id, body);
            return ResponseEntity.ok(updated);
        } catch (SecurityException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> listar(
            @RequestParam(required = false) String tema,
            @RequestParam(required = false) String nivel,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) Integer areaId,
            @RequestParam(required = false) Integer espId,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!au.esProfesorOAdmin()) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        List<PreguntaBancoDto> list = service.listar(au.id(), esAdmin(au), tema, nivel, tipo, areaId, espId);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/estudiante")
    public ResponseEntity<?> listarParaEstudiante(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Integer areaId,
            @RequestParam(required = false) Integer espId,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");

        List<PreguntaBancoDto> list = service.listarParaEstudiante(q, areaId, espId);
        return ResponseEntity.ok(list);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!au.esProfesorOAdmin()) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        try {
            service.eliminar(au.id(), esAdmin(au), id);
            return ResponseEntity.ok().build();
        } catch (SecurityException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }
    }
}