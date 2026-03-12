package org.example.service;

import org.example.dto.GuardarPreguntaRequest;
import org.example.dto.PreguntaBancoDto;
import org.example.repository.IPreguntaBancoRepository;
import org.example.repository.modelo.PreguntaBanco;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PreguntaBancoServiceImpl implements IPreguntaBancoService {

    private final IPreguntaBancoRepository repo;

    public PreguntaBancoServiceImpl(IPreguntaBancoRepository repo) {
        this.repo = repo;
    }

    private PreguntaBancoDto toDto(PreguntaBanco p) {
        PreguntaBancoDto dto = new PreguntaBancoDto();
        dto.setId(p.getId());
        dto.setTema(p.getTema());
        dto.setNivel(p.getNivel());
        dto.setTipo(p.getTipo());
        dto.setEnunciado(p.getEnunciado());
        dto.setRespuesta(p.getRespuesta());
        dto.setCreadoAt(p.getCreadoAt());

        dto.setAreaId(p.getAreaId());
        dto.setAreaNombre(p.getAreaNombre());
        dto.setEspId(p.getEspId());
        dto.setEspNombre(p.getEspNombre());

        return dto;
    }

    private void validar(GuardarPreguntaRequest req) {
        if (req == null) throw new IllegalArgumentException("Body vacío");
        if (req.getTema() == null || req.getTema().trim().isEmpty()) {
            throw new IllegalArgumentException("Tema requerido");
        }
        if (req.getEnunciado() == null || req.getEnunciado().trim().isEmpty()) {
            throw new IllegalArgumentException("Enunciado requerido");
        }
        if (req.getTipo() == null || req.getTipo().trim().isEmpty()) {
            throw new IllegalArgumentException("Tipo requerido");
        }
    }

    private String limpiarRespuesta(String respuesta) {
        if (respuesta == null) return null;
        String limpia = respuesta.trim();
        return limpia.isEmpty() ? null : limpia;
    }

    private void llenar(PreguntaBanco p, GuardarPreguntaRequest req, Integer creadorId) {
        p.setTema(req.getTema().trim());
        p.setNivel(req.getNivel());
        p.setTipo(req.getTipo().trim());
        p.setEnunciado(req.getEnunciado().trim());
        p.setRespuesta(limpiarRespuesta(req.getRespuesta()));
        p.setAreaId(req.getAreaId());
        p.setEspId(req.getEspId());
        p.setCreadoPor(creadorId);
    }

    @Override
    public PreguntaBancoDto crear(Integer profesorId, GuardarPreguntaRequest req) {
        validar(req);

        PreguntaBanco p = new PreguntaBanco();
        llenar(p, req, profesorId);

        Long id = repo.insertar(p);
        PreguntaBanco saved = repo.buscarPorId(id);
        return saved != null ? toDto(saved) : null;
    }

    @Override
    public PreguntaBancoDto actualizar(Integer profesorId, boolean esAdmin, Long id, GuardarPreguntaRequest req) {
        validar(req);

        PreguntaBanco existente = repo.buscarPorId(id);
        if (existente == null) throw new IllegalArgumentException("No existe");

        if (!esAdmin && !existente.getCreadoPor().equals(profesorId)) {
            throw new SecurityException("No permitido");
        }

        PreguntaBanco p = new PreguntaBanco();
        p.setId(id);
        llenar(p, req, existente.getCreadoPor());

        repo.actualizar(p);
        PreguntaBanco updated = repo.buscarPorId(id);
        return updated != null ? toDto(updated) : null;
    }

    @Override
    public void eliminar(Integer profesorId, boolean esAdmin, Long id) {
        PreguntaBanco p = repo.buscarPorId(id);
        if (p == null) return;

        if (!esAdmin && !p.getCreadoPor().equals(profesorId)) {
            throw new SecurityException("No permitido");
        }

        repo.eliminar(id);
    }

    @Override
    public List<PreguntaBancoDto> listar(Integer profesorId, boolean esAdmin,
                                         String tema, String nivel, String tipo, Integer areaId, Integer espId) {
        List<PreguntaBanco> list = repo.listarFiltrado(profesorId, esAdmin, tema, nivel, tipo, areaId, espId);
        return list.stream().map(this::toDto).toList();
    }

    @Override
    public List<PreguntaBancoDto> listarParaEstudiante(String q, Integer areaId, Integer espId) {
        List<PreguntaBanco> list = repo.listarPublico(q, areaId, espId);
        return list.stream().map(this::toDto).toList();
    }
}