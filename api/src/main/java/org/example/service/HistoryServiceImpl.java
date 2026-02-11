package org.example.service;

import org.example.dto.ClickRequest;
import org.example.dto.HistoryItemDto;
import org.example.dto.HistoryPageDto;
import org.example.repository.IHistoryRepository;
import org.example.repository.IResourcesRepository;
import org.example.repository.modelo.History;
import org.example.repository.modelo.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HistoryServiceImpl implements IHistoryService {

    private final IHistoryRepository historyRepository;
    private final IResourcesRepository resourcesRepository;

    public HistoryServiceImpl(IHistoryRepository historyRepository,
                              IResourcesRepository resourcesRepository) {
        this.historyRepository = historyRepository;
        this.resourcesRepository = resourcesRepository;
    }

    @Override
    public void registrarClick(ClickRequest request) {

        History h = new History();
        h.setUsuarioId(request.getUsuarioId());
        h.setQuery(request.getQuery());
        h.setRelevancia(request.getRelevancia());

        if ("OPENALEX".equalsIgnoreCase(request.getFuente())) {
            // ✅ EXTERNO
            h.setExternalSource("OPENALEX");
            h.setExternalTitle(request.getTitulo());
            h.setExternalUrl(request.getUrl());
            h.setYear(request.getYear());
            h.setRecursoId(null);
        } else {
            // ✅ INTERNO
            h.setRecursoId(request.getRecursoId());
            h.setExternalSource(null);
            h.setExternalTitle(null);
            h.setExternalUrl(null);
            h.setYear(null);
        }

        historyRepository.insertar(h);
    }

    @Override
    public HistoryPageDto listarPorUsuario(Integer usuarioId, Integer page, Integer size) {

        int safePage = page == null ? 0 : Math.max(page, 0);
        int safeSize = size == null ? 20 : Math.min(Math.max(size, 1), 50);
        int offset = safePage * safeSize;

        List<History> historyList =
                historyRepository.buscarPorUsuarioPaginado(usuarioId, offset, safeSize);

        Long total = historyRepository.contarPorUsuario(usuarioId);

        List<HistoryItemDto> items = new ArrayList<>();

        for (History h : historyList) {

            HistoryItemDto dto = new HistoryItemDto();
            dto.setFecha(h.getClickedAt());

            if (h.getRecursoId() != null) {
                // ✅ INTERNO
                Resource r = resourcesRepository.buscarPorId(h.getRecursoId());
                if (r != null) {
                    dto.setTitulo(r.getTitulo());
                    dto.setTipo(r.getTipo());
                    dto.setNivel(r.getNivel());
                    dto.setAnio(r.getAnio());
                    dto.setUrl(r.getUrl_archivo());
                    dto.setFuente("INTERNO");
                } else {
                    dto.setTitulo("Recurso no disponible (ID " + h.getRecursoId() + ")");
                    dto.setFuente("INTERNO");
                }
            } else {
                // ✅ OPENALEX
                dto.setTitulo(h.getExternalTitle());
                dto.setAnio(h.getYear());
                dto.setUrl(h.getExternalUrl());
                dto.setFuente("OPENALEX");
            }

            items.add(dto);
        }

        return new HistoryPageDto(items, total, safePage, safeSize);
    }
}
