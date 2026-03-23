package org.example.service;

import org.example.repository.IResourcesRepository;
import org.example.repository.modelo.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ResourceServiceImpl implements IResourceService {

    @Autowired
    private IResourcesRepository resourcesRepository;

    @Override
    public void crear(Resource resource) {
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

    // ✅ opcional: solo si quieres usar /batch
    @Override
    public List<Resource> buscarPorIds(List<Integer> ids) {
        // Si no tienes query en repository, déjalo así por ahora:
        // (pero entonces NO uses el endpoint /batch)
        return Collections.emptyList();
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