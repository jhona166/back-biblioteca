package org.example.service;

import org.example.repository.modelo.Topic;

import java.util.List;

public interface ITopicService {


   //public List<Topic> buscarTodos();

    public List<Topic> buscarPorAsignatura(Integer subjectId);

    public List<Topic> buscarPorNombre(String nombre);
}