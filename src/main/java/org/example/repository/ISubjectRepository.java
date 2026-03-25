package org.example.repository;

import org.example.repository.modelo.Subject;

import java.util.List;

public interface ISubjectRepository {

    void insertar(Subject subject);

    void actualizar(Subject subject);

    void eliminar(Integer id);

    Subject buscarPorId(Integer id);

    List<Subject> buscarTodos();

    List<Subject> buscarPorNombre(String nombre);

    Subject buscarPorAsignatura(String codigo);

    Integer obtenerSiguienteIdManual();
}