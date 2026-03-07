package org.example.service;

import org.example.repository.modelo.Subject;
import java.util.List;

public interface ISubjectService {
    List<Subject> buscarTodos();
    Subject buscarPorId(Integer id);
    Subject buscarPorAsignatura(String codigo);

    // ✅ Incluye temario
    List<Subject> buscarTodosTemas();
    Subject buscarPorIdTemas(Integer id);
}