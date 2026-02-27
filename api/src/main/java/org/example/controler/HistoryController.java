package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dto.ClickRequest;
import org.example.dto.HistoryPageDto;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.IHistoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/historial")
@CrossOrigin(origins = "*")
public class HistoryController {

    private final IHistoryService historyService;

    public HistoryController(IHistoryService historyService) {
        this.historyService = historyService;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    private boolean puedeAcceder(AuthUser au, Integer usuarioId) {
        return au != null && (au.esProfesorOAdmin() || au.id().equals(usuarioId));
    }

    @PostMapping("/click")
    public ResponseEntity<?> registrarClick(@RequestBody ClickRequest request, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");

        // si no viene usuarioId, lo tomo de sesión
        if (request.getUsuarioId() == null) request.setUsuarioId(au.id());

        if (!puedeAcceder(au, request.getUsuarioId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        if (request.getFuente() == null || request.getFuente().isBlank()) {
            request.setFuente("INTERNO");
        }

        if ("OPENALEX".equalsIgnoreCase(request.getFuente())) {
            if (request.getUrl() == null || request.getUrl().isBlank()) return ResponseEntity.badRequest().build();
            if (request.getTitulo() == null || request.getTitulo().isBlank()) return ResponseEntity.badRequest().build();
        } else {
            if (request.getRecursoId() == null) return ResponseEntity.badRequest().build();
        }

        historyService.registrarClick(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> listarPorUsuario(
            @PathVariable Integer usuarioId,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");

        if (!puedeAcceder(au, usuarioId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        HistoryPageDto dto = historyService.listarPorUsuario(usuarioId, page, size);
        return ResponseEntity.ok(dto);
    }
}