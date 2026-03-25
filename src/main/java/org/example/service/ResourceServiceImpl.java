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
    public Resource guardar(Resource resource) {
        normalizar(resource);
        resourcesRepository.insertar(resource);
        return resource;
    }

    @Override
    public void crear(Resource resource) {
        normalizar(resource);
        resourcesRepository.insertar(resource);
    }

    @Override
    public void actualizar(Resource resource) {
        normalizar(resource);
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
    public List<Resource> buscarPorIds(List<Integer> ids) {
        return resourcesRepository.buscarPorIds(ids);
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

    private void normalizar(Resource r) {
        if (r == null) return;

        if (r.getTitulo() != null) r.setTitulo(r.getTitulo().trim());
        if (r.getTipo() != null && !r.getTipo().isBlank()) r.setTipo(r.getTipo().trim().toUpperCase());
        if (r.getNivel() != null && !r.getNivel().isBlank()) r.setNivel(r.getNivel().trim().toUpperCase());
        if (r.getAutores() != null && r.getAutores().isBlank()) r.setAutores(null);
        if (r.getResumen() != null && r.getResumen().isBlank()) r.setResumen(null);
        if (r.getIdioma() != null && !r.getIdioma().isBlank()) r.setIdioma(r.getIdioma().trim().toUpperCase());

        if (r.getFuente() != null && !r.getFuente().isBlank()) {
            r.setFuente(r.getFuente().trim().toUpperCase());
        } else {
            r.setFuente("INTERNO");
        }

        if (r.getUrl() != null && r.getUrl().isBlank()) r.setUrl(null);
        if (r.getDoi() != null && r.getDoi().isBlank()) r.setDoi(null);
        if (r.getPdfUrl() != null && r.getPdfUrl().isBlank()) r.setPdfUrl(null);
        if (r.getLandingPageUrl() != null && r.getLandingPageUrl().isBlank()) r.setLandingPageUrl(null);
        if (r.getOpenalexUrl() != null && r.getOpenalexUrl().isBlank()) r.setOpenalexUrl(null);
        if (r.getUrlArchivo() != null && r.getUrlArchivo().isBlank()) r.setUrlArchivo(null);

        // para OpenAlex, guardamos los metadatos externos
        // pero mantenemos urlArchivo en "Sin archivo" solo para cumplir si la BD lo exige
        if ("OPENALEX".equalsIgnoreCase(r.getFuente())) {
            if (r.getUrlArchivo() == null) {
                r.setUrlArchivo("Sin archivo");
            }
        }
    }
}