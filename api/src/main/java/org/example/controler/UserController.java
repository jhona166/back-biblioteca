package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.repository.modelo.User;
import org.example.security.AuthContext;
import org.example.security.AuthTokenService;
import org.example.security.AuthUser;
import org.example.service.ITraceService;
import org.example.service.IUsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UserController {

    private final IUsuarioService usuarioService;
    private final AuthTokenService tokenService;
    private final ITraceService traceService;

    public UserController(IUsuarioService usuarioService,
                          AuthTokenService tokenService,
                          ITraceService traceService) {
        this.usuarioService = usuarioService;
        this.tokenService = tokenService;
        this.traceService = traceService;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    private boolean esProfesorOAdmin(AuthUser u) {
        return u != null && u.esProfesorOAdmin();
    }

    @GetMapping
    public ResponseEntity<?> listarTodos(HttpServletRequest req) {
        AuthUser au = auth(req);
        if (!esProfesorOAdmin(au)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        List<User> list = usuarioService.buscarTodos();
        list.forEach(u -> u.setContrasenia(null));
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (au == null) return ResponseEntity.status(401).body("No autorizado");

        if (!esProfesorOAdmin(au) && !au.id().equals(id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        User u = usuarioService.buscarPorId(id);
        if (u == null) return ResponseEntity.notFound().build();

        u.setContrasenia(null);
        return ResponseEntity.ok(u);
    }

    @GetMapping("/por-nombre")
    public ResponseEntity<?> buscarPorNombre(@RequestParam String nombre, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (!esProfesorOAdmin(au)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        List<User> list = usuarioService.buscarPorNombre(nombre);
        list.forEach(u -> u.setContrasenia(null));
        return ResponseEntity.ok(list);
    }

    @GetMapping("/por-rol")
    public ResponseEntity<?> buscarPorRol(@RequestParam String rol, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (!esProfesorOAdmin(au)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        List<User> list = usuarioService.buscarPorRol(rol);
        list.forEach(u -> u.setContrasenia(null));
        return ResponseEntity.ok(list);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {
            String contrasenia = req.getContrasenia();
            if ((contrasenia == null || contrasenia.isBlank()) && req.getPassword() != null) {
                contrasenia = req.getPassword();
            }

            User u = usuarioService.login(req.getCorreo(), contrasenia);

            traceService.registrarLogin(u.getId());

            u.setContrasenia(null);

            String token = tokenService.issueToken(u);
            return ResponseEntity.ok(new LoginResponse(token, u));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno al iniciar sesión.");
        }
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody User user) {
        try {
            usuarioService.crear(user);
            user.setContrasenia(null);
            return ResponseEntity.ok(user);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody User user, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (!esProfesorOAdmin(au)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        User existente = usuarioService.buscarPorId(id);
        if (existente == null) return ResponseEntity.notFound().build();

        user.setId(id);
        usuarioService.actualizar(user);
        user.setContrasenia(null);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id, HttpServletRequest req) {
        AuthUser au = auth(req);
        if (!esProfesorOAdmin(au)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No permitido");
        }

        User existente = usuarioService.buscarPorId(id);
        if (existente == null) return ResponseEntity.notFound().build();

        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    public static class LoginRequest {
        private String correo;
        private String contrasenia;
        private String password;

        public String getCorreo() {
            return correo;
        }

        public void setCorreo(String correo) {
            this.correo = correo;
        }

        public String getContrasenia() {
            return contrasenia;
        }

        public void setContrasenia(String contrasenia) {
            this.contrasenia = contrasenia;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    public static class LoginResponse {
        private String token;
        private User user;

        public LoginResponse(String token, User user) {
            this.token = token;
            this.user = user;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }
    }
}