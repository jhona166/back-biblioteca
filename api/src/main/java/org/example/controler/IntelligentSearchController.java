package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.repository.modelo.Resource;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.IntelligentSearchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/busqueda")
@CrossOrigin(origins = "*")
public class IntelligentSearchController {

    private final IntelligentSearchService intelligentSearchService;

    public IntelligentSearchController(IntelligentSearchService intelligentSearchService) {
        this.intelligentSearchService = intelligentSearchService;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    @GetMapping("/inteligente")
    public ResponseEntity<?> buscarInteligente(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Integer subjectId,
            @RequestParam(required = false) Integer topicId,
            @RequestParam(required = false) String nivel,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) Integer usuarioId,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");

        Integer targetId = au.esProfesorOAdmin() ? usuarioId : au.id();

        // si estudiante intenta mandar otro usuarioId
        if (!au.esProfesorOAdmin() && usuarioId != null && !au.id().equals(usuarioId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        List<Resource> res = intelligentSearchService.buscarInteligente(q, subjectId, topicId, nivel, tipo, targetId);
        return ResponseEntity.ok(res);
    }
}