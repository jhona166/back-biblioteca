package org.example.repository;

import org.example.repository.modelo.Subject;
import java.util.List;

public interface ISubjectRepository {
    List<Subject> buscarTodos();
    Subject buscarPorId(Integer id);
    Subject buscarPorAsignatura(String codigo);

    // ✅ Temario desde asignatura_descripcion
    List<String> buscarTemarioPorAsigId(Integer asigId);
}