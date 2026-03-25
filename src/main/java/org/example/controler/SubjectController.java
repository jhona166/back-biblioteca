package org.example.controler;

import org.example.repository.modelo.Subject;
import org.example.service.ISubjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/asignaturas")
public class SubjectController {

    private final ISubjectService subjectService;

    public SubjectController(ISubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping
    public List<Subject> listarTodos() {
        return subjectService.buscarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subject> buscarPorId(@PathVariable Integer id) {
        Subject s = subjectService.buscarPorId(id);
        return (s == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(s);
    }

    @GetMapping("/por-nombre")
    public List<Subject> buscarPorNombre(@RequestParam String nombre) {
        return subjectService.buscarPorNombre(nombre);
    }

    @GetMapping("/por-codigo/{codigo}")
    public ResponseEntity<Subject> buscarPorCodigo(@PathVariable String codigo) {
        Subject s = subjectService.buscarPorCodigo(codigo);
        return (s == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(s);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Subject subject) {
        try {
            subjectService.crear(subject);
            return ResponseEntity.status(HttpStatus.CREATED).body(subject);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "mensaje", e.getMessage()
            ));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "mensaje", "No se pudo crear la materia.",
                    "detalle", e.getMessage()
            ));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Subject subject) {
        try {
            Subject existente = subjectService.buscarPorId(id);
            if (existente == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "mensaje", "Materia no encontrada."
                ));
            }

            subject.setId(id);
            subjectService.actualizar(subject);
            return ResponseEntity.ok(subject);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "mensaje", e.getMessage()
            ));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "mensaje", "No se pudo actualizar la materia.",
                    "detalle", e.getMessage()
            ));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            Subject existente = subjectService.buscarPorId(id);
            if (existente == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "mensaje", "Materia no encontrada."
                ));
            }

            subjectService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "mensaje", "No se pudo eliminar la materia.",
                    "detalle", e.getMessage()
            ));
        }
    }
}