package org.example.service;

import org.example.repository.modelo.Subject;

import java.util.List;

public interface ISubjectService {

    public void crear(Subject subject);

    public void actualizar(Subject subject);

    public void eliminar(Integer id);

    public Subject buscarPorId(Integer id);

    public List<Subject> buscarTodos();

    public List<Subject> buscarPorNombre(String nombre);

    public Subject buscarPorCodigo(String codigo);
}
