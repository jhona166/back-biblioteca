package org.example.service;

import org.example.repository.ITopicRepository;
import org.example.repository.modelo.Topic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicServiceImpl implements ITopicService {

    @Autowired
    private ITopicRepository topicRepository;


    @Override
    public List<Topic> buscarPorAsignatura(Integer subjectId) {
        return topicRepository.buscarPorSubject_Id(subjectId);
    }

    @Override
    public List<Topic> buscarPorNombre(String nombre) {
        return topicRepository.buscarPorNombre(nombre);
    }
}
