package org.example.service;

import org.example.repository.IResourcesRepository;
import org.example.repository.modelo.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceServiceImpl implements IResourceService {

    @Autowired
    private IResourcesRepository resourcesRepository;

    @Override
    public void crear(Resource resource) {
        // aquí podrías validar que subject_id y topic_id existan
        resourcesRepository.insertar(resource);
    }

    @Override
    public void actualizar(Resource resource) {
        resourcesRepository.actualizar(resource);
    }

    @Override
    public void eliminar(Integer id) {
        resourcesRepository.eliminar(id);
    }

    @Override
    public Resource buscarPorId(Integer id) {
        return resourcesRepository.buscarPorId(id);
    }

    @Override
    public List<Resource> buscarRecursos(String q,
                                         Integer subjectId,
                                         Integer topicId,
                                         String nivel,
                                         String tipo) {
        return resourcesRepository.buscarRecursos(q, subjectId, topicId, nivel, tipo);
    }

    @Override
    public List<Resource> buscarRecursosPopulares(Integer subjectId,
                                                  String nivel) {
        return resourcesRepository.buscarRecursosPopulares(subjectId, nivel);
    }
}
