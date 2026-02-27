package org.example.repository;

import org.example.repository.modelo.Topic;

import java.util.List;

public interface ITopicRepository {
    //Obtener todos los temas de una asignatura por su id
    public List<Topic> buscarPorSubject_Id(Integer subjectId);

    //Buscar temas por nombre, util para el buscador
    public List<Topic> buscarPorNombre(String nombre);

}

