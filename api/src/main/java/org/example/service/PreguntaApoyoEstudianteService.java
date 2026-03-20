package org.example.service;

import org.example.dto.AreaEspecificaDto;
import org.example.dto.AreaEstudioDto;
import org.example.dto.PreguntaApoyoEstudianteRequest;
import org.example.dto.PreguntaApoyoEstudianteResponse;
import org.example.repository.IAreaRepository;
import org.example.repository.PreguntaApoyoEstudianteRepository;
import org.example.repository.modelo.PreguntaApoyoEstudiante;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PreguntaApoyoEstudianteService {

    private final PreguntaApoyoEstudianteRepository repository;
    private final IAreaRepository areaRepository;

    public PreguntaApoyoEstudianteService(
            PreguntaApoyoEstudianteRepository repository,
            IAreaRepository areaRepository
    ) {
        this.repository = repository;
        this.areaRepository = areaRepository;
    }

    public PreguntaApoyoEstudiante guardar(PreguntaApoyoEstudianteRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("La solicitud no puede ser nula.");
        }

        if (request.getUsuarioId() == null) {
            throw new IllegalArgumentException("El usuario es obligatorio.");
        }

        if (request.getTema() == null || request.getTema().trim().isEmpty()) {
            throw new IllegalArgumentException("El tema es obligatorio.");
        }

        if (request.getNivel() == null || request.getNivel().trim().isEmpty()) {
            throw new IllegalArgumentException("El nivel es obligatorio.");
        }

        if (request.getTipo() == null || request.getTipo().trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo es obligatorio.");
        }

        if (request.getEnunciado() == null || request.getEnunciado().trim().isEmpty()) {
            throw new IllegalArgumentException("El enunciado es obligatorio.");
        }

        PreguntaApoyoEstudiante p = new PreguntaApoyoEstudiante();
        p.setUsuarioId(request.getUsuarioId());
        p.setAreaId(request.getAreaId());
        p.setEspId(request.getEspId());
        p.setTema(request.getTema().trim());
        p.setNivel(request.getNivel().trim());
        p.setTipo(request.getTipo().trim());
        p.setEnunciado(request.getEnunciado().trim());
        p.setRespuesta(
                request.getRespuesta() != null && !request.getRespuesta().trim().isEmpty()
                        ? request.getRespuesta().trim()
                        : null
        );

        return repository.save(p);
    }

    public List<PreguntaApoyoEstudianteResponse> listarPorUsuario(Integer usuarioId) {
        return repository.findByUsuarioIdOrderByFechaCreacionDesc(usuarioId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public PreguntaApoyoEstudiante buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pregunta no encontrada."));
    }

    public void eliminar(Integer id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Pregunta no encontrada.");
        }
        repository.deleteById(id);
    }

    private PreguntaApoyoEstudianteResponse mapToResponse(PreguntaApoyoEstudiante p) {
        PreguntaApoyoEstudianteResponse dto = new PreguntaApoyoEstudianteResponse();
        dto.setId(p.getId());
        dto.setUsuarioId(p.getUsuarioId());
        dto.setAreaId(p.getAreaId());
        dto.setEspId(p.getEspId());
        dto.setTema(p.getTema());
        dto.setNivel(p.getNivel());
        dto.setTipo(p.getTipo());
        dto.setEnunciado(p.getEnunciado());
        dto.setRespuesta(p.getRespuesta());

        if (p.getAreaId() != null) {
            List<AreaEstudioDto> areas = areaRepository.listarAreas();
            areas.stream()
                    .filter(a -> a.getId() != null && a.getId().equals(p.getAreaId()))
                    .findFirst()
                    .ifPresent(a -> dto.setAreaNombre(a.getNombre()));
        }

        if (p.getAreaId() != null && p.getEspId() != null) {
            List<AreaEspecificaDto> especificas = areaRepository.listarEspecificas(p.getAreaId());
            especificas.stream()
                    .filter(e -> e.getId() != null && e.getId().equals(p.getEspId()))
                    .findFirst()
                    .ifPresent(e -> dto.setEspNombre(e.getNombre()));
        }

        return dto;
    }
}