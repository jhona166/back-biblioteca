package org.example.service;

import org.example.repository.modelo.Resource;

import java.util.List;

public interface IResourceService {

    Resource guardar(Resource resource);

    void crear(Resource resource);

    void actualizar(Resource resource);

    void eliminar(Integer id);

    Resource buscarPorId(Integer id);

    List<Resource> buscarPorIds(List<Integer> ids);

    List<Resource> buscarRecursos(
            String q,
            Integer subjectId,
            Integer topicId,
            String nivel,
            String tipo
    );

    List<Resource> buscarRecursosPopulares(
            Integer subjectId,
            String nivel
    );
}