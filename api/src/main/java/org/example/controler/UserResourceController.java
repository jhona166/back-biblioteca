package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dto.UserResourceRequest;
import org.example.repository.modelo.UserResource;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.IUserResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-resources")
@CrossOrigin(origins = "*")
public class UserResourceController {

    private final IUserResourceService userResourceService;

    @Autowired
    public UserResourceController(IUserResourceService userResourceService) {
        this.userResourceService = userResourceService;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    private boolean puedeAcceder(AuthUser au, Integer usuarioId) {
        return au != null && (au.esProfesorOAdmin() || au.id().equals(usuarioId));
    }

    private String normTipo(String t) {
        return (t == null) ? null : t.trim().toUpperCase();
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody UserResourceRequest reqBody, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");

        if (reqBody.getUsuarioId() == null) reqBody.setUsuarioId(au.id());

        if (!puedeAcceder(au, reqBody.getUsuarioId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        String tipo = normTipo(reqBody.getTipo());

        boolean existe = userResourceService.existe(
                reqBody.getUsuarioId(),
                reqBody.getRecursoId(),
                reqBody.getSemestreId(),
                reqBody.getMateriaId(),
                tipo
        );

        if (existe) {
            return ResponseEntity.ok(
                    userResourceService.buscarDuplicado(
                            reqBody.getUsuarioId(),
                            reqBody.getRecursoId(),
                            reqBody.getSemestreId(),
                            reqBody.getMateriaId(),
                            tipo
                    ).orElse(null)
            );
        }

        UserResource ur = new UserResource();
        ur.setUsuarioId(reqBody.getUsuarioId());
        ur.setRecursoId(reqBody.getRecursoId());
        ur.setSemestreId(reqBody.getSemestreId());
        ur.setMateriaId(reqBody.getMateriaId());
        ur.setTipo(tipo);

        userResourceService.crear(ur);
        return ResponseEntity.ok(ur);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> listarPorUsuarioYTipo(
            @PathVariable Integer usuarioId,
            @RequestParam(required = false) String tipo,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!puedeAcceder(au, usuarioId)) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        if (tipo == null || tipo.isBlank()) {
            return ResponseEntity.ok(userResourceService.buscarPorUsuarioId(usuarioId));
        }
        return ResponseEntity.ok(userResourceService.buscarPorUsuarioIdYTipo(usuarioId, normTipo(tipo)));
    }

    @GetMapping("/usuario/{usuarioId}/paged")
    public ResponseEntity<?> listarPorUsuarioYTipoPaginado(
            @PathVariable Integer usuarioId,
            @RequestParam String tipo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!puedeAcceder(au, usuarioId)) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        List<UserResource> all = userResourceService.buscarPorUsuarioIdYTipo(usuarioId, normTipo(tipo));

        int from = Math.min(page * size, all.size());
        int to = Math.min(from + size, all.size());
        List<UserResource> slice = all.subList(from, to);

        return ResponseEntity.ok(new PageImpl<>(slice, PageRequest.of(page, size), all.size()));
    }

    @GetMapping("/ruta/usuario/{usuarioId}")
    public ResponseEntity<?> listarRutaPorSemestreMateria(
            @PathVariable Integer usuarioId,
            @RequestParam String semestre,
            @RequestParam(required = false) Integer materiaId,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!puedeAcceder(au, usuarioId)) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        if (materiaId == null) {
            return ResponseEntity.ok(userResourceService.buscarPorUsuarioIdYTipoYSemestre(usuarioId, "RUTA", semestre));
        }
        return ResponseEntity.ok(userResourceService.buscarPorUsuarioIdYTipoYSemestreYMateria(usuarioId, "RUTA", semestre, materiaId));
    }

    @DeleteMapping
    public ResponseEntity<?> eliminarUno(
            @RequestParam Integer usuarioId,
            @RequestParam Integer recursoId,
            @RequestParam(required = false) String semestreId,
            @RequestParam(required = false) Integer materiaId,
            @RequestParam String tipo,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!puedeAcceder(au, usuarioId)) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        userResourceService.eliminarPorUsuarioRecursoSemestreMateriaTipo(
                usuarioId, recursoId, semestreId, materiaId, normTipo(tipo)
        );

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> eliminarTodoPorTipo(
            @PathVariable Integer usuarioId,
            @RequestParam String tipo,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");
        if (!puedeAcceder(au, usuarioId)) return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");

        userResourceService.eliminarPorUsuarioYTipo(usuarioId, normTipo(tipo));
        return ResponseEntity.ok().build();
    }
}