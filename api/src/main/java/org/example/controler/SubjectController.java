package org.example.controler;

import org.example.repository.modelo.Subject;
import org.example.service.ISubjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asignaturas")
@CrossOrigin
public class SubjectController {

    private final ISubjectService service;

    public SubjectController(ISubjectService service) {
        this.service = service;
    }

    // /api/asignaturas
    // /api/asignaturas?temas=true
    @GetMapping
    public List<Subject> listar(@RequestParam(name = "temas", required = false, defaultValue = "false") boolean temas) {
        return temas ? service.buscarTodosTemas() : service.buscarTodos();
    }

    // /api/asignaturas/1
    // /api/asignaturas/1?temas=true
    @GetMapping("/{id}")
    public Subject buscarPorId(@PathVariable Integer id,
                               @RequestParam(name = "temas", required = false, defaultValue = "false") boolean temas) {
        return temas ? service.buscarPorIdTemas(id) : service.buscarPorId(id);
    }

    @GetMapping("/codigo/{codigo}")
    public Subject buscarPorAsignatura(@PathVariable String codigo) {
        return service.buscarPorAsignatura(codigo);
    }
}