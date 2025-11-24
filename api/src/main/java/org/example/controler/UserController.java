package org.example.controler;


import org.example.repository.modelo.User;
import org.example.service.IUsuarioService;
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
        return (u == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(u);
    }

    // BUSCAR POR NOMBRE
    // /api/usuarios/por-nombre?nombre=Juan
    @GetMapping("/por-nombre")
    public List<User> buscarPorNombre(@RequestParam String nombre) {
        return usuarioService.buscarPorNombre(nombre);
    }

    // BUSCAR POR ROL
    // /api/usuarios/por-rol?rol=ESTUDIANTE
    @GetMapping("/por-rol")
    public List<User> buscarPorRol(@RequestParam String rol) {
        return usuarioService.buscarPorRol(rol);
    }

    // CREAR USUARIO
    @PostMapping
    public ResponseEntity<User> crear(@RequestBody User user) {
        usuarioService.crear(user);
        return ResponseEntity.ok(user);
    }

    // ACTUALIZAR USUARIO
    @PutMapping("/{id}")
    public ResponseEntity<User> actualizar(@PathVariable Integer id,
                                           @RequestBody User user) {
        User existente = usuarioService.buscarPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        user.setId(id);
        usuarioService.actualizar(user);
        return ResponseEntity.ok(user);
    }

    // ELIMINAR USUARIO
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        User existente = usuarioService.buscarPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
