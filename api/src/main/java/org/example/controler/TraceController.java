package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dto.TraceResumenDto;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.ITraceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trace")
@CrossOrigin(origins = "*")
public class TraceController {

    private final ITraceService traceService;

    public TraceController(ITraceService traceService) {
        this.traceService = traceService;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    // ✅ cualquier usuario logueado marca actividad
    @PostMapping("/heartbeat")
    public ResponseEntity<?> heartbeat(HttpServletRequest req) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");

        traceService.registrarActividad(au.id());
        return ResponseEntity.ok().build();
    }

    // ✅ profesor/admin ve resumen de estudiantes
    @GetMapping("/estudiantes")
    public ResponseEntity<?> estudiantes(
            @RequestParam(defaultValue = "5") int onlineMinutes,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!au.esProfesorOAdmin()) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        List<TraceResumenDto> data = traceService.resumenEstudiantes(onlineMinutes);
        return ResponseEntity.ok(data);
    }
}