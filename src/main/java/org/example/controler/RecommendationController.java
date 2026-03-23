package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dto.RecommendationResponseDto;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.IRecommendationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recomendaciones")
public class RecommendationController {

    private final IRecommendationService recommendationService;

    public RecommendationController(IRecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> recomendar(
            @PathVariable Integer usuarioId,
            @RequestParam(required = false) Integer n,
            @RequestParam(required = false) Double epsilon,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No autorizado");
        }

        Integer targetId = au.esProfesorOAdmin() ? usuarioId : au.id();

        if (!au.esProfesorOAdmin() && !au.id().equals(usuarioId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        try {
            RecommendationResponseDto dto = recommendationService.recomendar(targetId, n, epsilon);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("No se pudieron cargar recomendaciones.");
        }
    }
}