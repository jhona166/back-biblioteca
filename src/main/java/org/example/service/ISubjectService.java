package org.example.service;

import org.example.repository.modelo.Subject;

import java.util.List;

public interface ISubjectService {

    void crear(Subject subject);

    void actualizar(Subject subject);

    void eliminar(Integer id);

    Subject buscarPorId(Integer id);

    List<Subject> buscarTodos();

    List<Subject> buscarPorNombre(String nombre);

    Subject buscarPorCodigo(String codigo);
}