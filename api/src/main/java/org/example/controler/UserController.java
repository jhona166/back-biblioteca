package org.example.controler;

import org.example.repository.modelo.User;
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

    public UserController(IUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // LISTAR TODOS
    @GetMapping
    public List<User> listarTodos() {
        return usuarioService.buscarTodos();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<User> buscarPorId(@PathVariable Integer id) {
        User u = usuarioService.buscarPorId(id);
        if (u == null) return ResponseEntity.notFound().build();

        // ✅ no devolver contraseña
        u.setContrasenia(null);
        return ResponseEntity.ok(u);
    }

    // BUSCAR POR NOMBRE
    @GetMapping("/por-nombre")
    public List<User> buscarPorNombre(@RequestParam String nombre) {
        List<User> list = usuarioService.buscarPorNombre(nombre);
        list.forEach(u -> u.setContrasenia(null));
        return list;
    }

    // BUSCAR POR ROL
    @GetMapping("/por-rol")
    public List<User> buscarPorRol(@RequestParam String rol) {
        List<User> list = usuarioService.buscarPorRol(rol);
        list.forEach(u -> u.setContrasenia(null));
        return list;
    }

    // ✅ LOGIN REAL (VALIDA EN BD)
    // POST /api/usuarios/login
    // body: { "correo": "...", "contrasenia": "..." }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        // Permite compatibilidad si el frontend manda "password"
        String contrasenia = req.getContrasenia();
        if ((contrasenia == null || contrasenia.isBlank()) && req.getPassword() != null) {
            contrasenia = req.getPassword();
        }

        User u = usuarioService.login(req.getCorreo(), contrasenia);

        if (u == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
        }

        // ✅ no devolver contraseña
        u.setContrasenia(null);

        // Opción A (recomendada con tu front actual si guardas data.user):
        return ResponseEntity.ok(new LoginResponse(u));

        // Opción B (si quieres devolver el usuario directo):
        // return ResponseEntity.ok(u);
    }

    // CREAR USUARIO
    @PostMapping
    public ResponseEntity<User> crear(@RequestBody User user) {
        usuarioService.crear(user);

        // ✅ no devolver contraseña
        user.setContrasenia(null);
        return ResponseEntity.ok(user);
    }

    // ACTUALIZAR USUARIO
    @PutMapping("/{id}")
    public ResponseEntity<User> actualizar(@PathVariable Integer id, @RequestBody User user) {
        User existente = usuarioService.buscarPorId(id);
        if (existente == null) return ResponseEntity.notFound().build();

        user.setId(id);
        usuarioService.actualizar(user);

        // ✅ no devolver contraseña
        user.setContrasenia(null);
        return ResponseEntity.ok(user);
    }

    // ELIMINAR USUARIO
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        User existente = usuarioService.buscarPorId(id);
        if (existente == null) return ResponseEntity.notFound().build();

        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ DTOs internos
    public static class LoginRequest {
        private String correo;

        // acepta el nombre correcto
        private String contrasenia;

        // acepta el nombre alterno por si el front manda "password"
        private String password;

        public String getCorreo() { return correo; }
        public void setCorreo(String correo) { this.correo = correo; }

        public String getContrasenia() { return contrasenia; }
        public void setContrasenia(String contrasenia) { this.contrasenia = contrasenia; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class LoginResponse {
        private User user;

        public LoginResponse(User user) { this.user = user; }

        public User getUser() { return user; }
        public void setUser(User user) { this.user = user; }
    }
}
