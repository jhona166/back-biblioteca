package org.example.service;

import org.example.dto.PreguntaApoyoEstudianteRequest;
import org.example.dto.PreguntaApoyoEstudianteResponse;
import org.example.repository.PreguntaApoyoEstudianteRepository;
import org.example.repository.modelo.PreguntaApoyoEstudiante;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PreguntaApoyoEstudianteService {

    private final PreguntaApoyoEstudianteRepository repository;

    public PreguntaApoyoEstudianteService(PreguntaApoyoEstudianteRepository repository) {
        this.repository = repository;
    }

    public PreguntaApoyoEstudiante guardar(PreguntaApoyoEstudianteRequest request) {
        if (request.getUsuarioId() == null) {
            throw new IllegalArgumentException("El usuario es obligatorio.");
        }

        if (request.getPregunta() == null || request.getPregunta().isBlank()) {
            throw new IllegalArgumentException("La pregunta es obligatoria.");
        }

        if (request.getTema() == null || request.getTema().isBlank()) {
            throw new IllegalArgumentException("El tema es obligatorio.");
        }

        if (request.getNivel() == null || request.getNivel().isBlank()) {
            throw new IllegalArgumentException("El nivel es obligatorio.");
        }

        PreguntaApoyoEstudiante entity = new PreguntaApoyoEstudiante();
        entity.setUsuarioId(request.getUsuarioId());
        entity.setPregunta(request.getPregunta().trim());
        entity.setRespuesta(request.getRespuesta() == null ? "" : request.getRespuesta().trim());
        entity.setTema(request.getTema().trim());
        entity.setAreaId(request.getAreaId());
        entity.setEspId(request.getEspId());
        entity.setNivel(request.getNivel().trim());
        entity.setTipo(
                request.getTipo() == null || request.getTipo().isBlank()
                        ? "GENERADA_IA"
                        : request.getTipo().trim()
        );

        return repository.save(entity);
    }

    public List<PreguntaApoyoEstudianteResponse> listarPorUsuario(Integer usuarioId) {
        return repository.findByUsuarioIdOrderByFechaCreacionDesc(usuarioId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public PreguntaApoyoEstudiante buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("La pregunta no existe."));
    }

    public void eliminar(Integer id) {
        PreguntaApoyoEstudiante entity = buscarPorId(id);
        repository.delete(entity);
    }

    private PreguntaApoyoEstudianteResponse toResponse(PreguntaApoyoEstudiante entity) {
        PreguntaApoyoEstudianteResponse dto = new PreguntaApoyoEstudianteResponse();
        dto.setId(entity.getId());
        dto.setUsuarioId(entity.getUsuarioId());
        dto.setAreaId(entity.getAreaId());
        dto.setEspId(entity.getEspId());
        dto.setTema(entity.getTema());
        dto.setNivel(entity.getNivel());
        dto.setTipo(entity.getTipo());
        dto.setPregunta(entity.getPregunta());
        dto.setRespuesta(entity.getRespuesta());
        dto.setFechaCreacion(entity.getFechaCreacion());
        return dto;
    }
}