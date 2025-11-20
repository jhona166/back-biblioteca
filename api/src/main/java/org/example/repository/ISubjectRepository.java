package org.example.repository;

import org.example.repository.modelo.Subject;

import java.util.List;

public interface ISubjectRepository
{
    // ==== CRUD básico ====

    public void insertar(Subject subject);

    public void actualizar(Subject subject);

    public void eliminar(Integer id);

    Subject buscarPorId(Integer id);

    List<Subject> buscarTodos();

    // ==== Búsquedas específicas ====

    //buscar por nombre ignorar camelCase
    public List<Subject> buscarPorNombre(String nombre);
    //buscar por codigo de asignatura
    public Subject buscarPorAsignatura(String codigo);



}
