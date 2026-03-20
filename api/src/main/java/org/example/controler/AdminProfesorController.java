package org.example.controler;

import org.example.dto.RechazoProfesorRequest;
import org.example.repository.modelo.User;
import org.example.service.RegistroService;
import org.springframework.web.bind.annotation.*;
import org.example.dto.AprobarProfesorRequest;


import java.util.List;
import java.util.Map;

@RestController

@RequestMapping("/api/admin/profesores")
@CrossOrigin(origins = "*")
public class AdminProfesorController {

    private final RegistroService registroService;

    public AdminProfesorController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @GetMapping("/pendientes")
    public List<User> listarPendientes() {
        return registroService.listarProfesoresPendientes();
    }

    @PostMapping("/{id}/aprobar")
    public Map<String, String> aprobarProfesor(
            @PathVariable("id") Integer userId,
            @RequestBody AprobarProfesorRequest request
    ) {
        registroService.aprobarProfesor(userId, request.getAdminId(), request.getComentario());
        return Map.of("mensaje", "Profesor aprobado correctamente.");
    }

    @PostMapping("/{id}/rechazar")
    public Map<String, String> rechazarProfesor(
            @PathVariable("id") Integer userId,
            @RequestBody RechazoProfesorRequest request
    ) {
        registroService.rechazarProfesor(userId, request.getAdminId(), request.getMotivo());
        return Map.of("mensaje", "Profesor rechazado correctamente.");
    }
}