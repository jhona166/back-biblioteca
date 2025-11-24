package org.example.controler;

import org.example.repository.modelo.Subject;
import org.example.service.ISubjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asignaturas")
@CrossOrigin(origins = "*")
public class SubjectController {

    private final ISubjectService subjectService;

    public SubjectController(ISubjectService subjectService) {
        this.subjectService = subjectService;
    }

    // LISTAR TODAS LAS ASIGNATURAS
    @GetMapping
    public List<Subject> listarTodos() {
        return subjectService.buscarTodos();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Subject> buscarPorId(@PathVariable Integer id) {
        Subject s = subjectService.buscarPorId(id);
        return (s == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(s);
    }

    // BUSCAR POR NOMBRE (like)
    // /api/asignaturas/por-nombre?nombre=materiales
    @GetMapping("/por-nombre")
    public List<Subject> buscarPorNombre(@RequestParam String nombre) {
        return subjectService.buscarPorNombre(nombre);
    }

    // BUSCAR POR CÓDIGO
    // /api/asignaturas/por-codigo/MAT401
    @GetMapping("/por-codigo/{codigo}")
    public ResponseEntity<Subject> buscarPorCodigo(@PathVariable String codigo) {
        Subject s = subjectService.buscarPorCodigo(codigo);
        return (s == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(s);
    }

    // CREAR ASIGNATURA
    @PostMapping
    public ResponseEntity<Subject> crear(@RequestBody Subject subject) {
        subjectService.crear(subject);
        return ResponseEntity.ok(subject);
    }

    // ACTUALIZAR ASIGNATURA
    @PutMapping("/{id}")
    public ResponseEntity<Subject> actualizar(@PathVariable Integer id,
                                              @RequestBody Subject subject) {
        Subject existente = subjectService.buscarPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        subject.setId(id);
        subjectService.actualizar(subject);
        return ResponseEntity.ok(subject);
    }

    // ELIMINAR ASIGNATURA
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        Subject existente = subjectService.buscarPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        subjectService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
