package org.example.service;

import org.example.repository.modelo.Resource;

import java.util.List;

public interface IResourceService {

    public void crear(Resource resource);

    public void actualizar(Resource resource);

    public void eliminar(Integer id);

    public Resource buscarPorId(Integer id);

    public List<Resource> buscarRecursos(String q,
                                  Integer subjectId,
                                  Integer topicId,
                                  String nivel,
                                  String tipo);

    public List<Resource> buscarRecursosPopulares(Integer subjectId,
                                           String nivel);
}