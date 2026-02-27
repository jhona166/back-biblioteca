package org.example.service;

import org.example.repository.modelo.Resource;

import java.util.Collections;
import java.util.List;

public interface IResourceService {

    // =========================
    // CRUD BÁSICO
    // =========================
    void crear(Resource resource);

    void actualizar(Resource resource);

    void eliminar(Integer id);

    // ✅ ya existe (devuelve Resource)
    Resource buscarPorId(Integer id);

    // ✅ Para que tu controller pueda hacer: resourceService.guardar(recurso)
    default Resource guardar(Resource resource) {
        crear(resource);
        return resource;
    }

    // =========================
    // ✅ NUEVO: BUSCAR POR VARIOS IDS (para Casillero / Ruta)
    // =========================
    default List<Resource> buscarPorIds(List<Integer> ids) {
        // si no quieres implementarlo todavía, al menos no rompe el build
        return Collections.emptyList();
    }

    // =========================
    // BÚSQUEDAS
    // =========================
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