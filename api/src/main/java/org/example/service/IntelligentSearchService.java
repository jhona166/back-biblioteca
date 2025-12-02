package org.example.service;

import org.example.repository.IHistoryRepository;
import org.example.repository.IResourcesRepository;
import org.example.repository.modelo.Resource;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class IntelligentSearchService {

    private final IResourcesRepository resourcesRepository;
    private final IHistoryRepository historyRepository;

    public IntelligentSearchService(IResourcesRepository resourcesRepository,
                                    IHistoryRepository historyRepository) {
        this.resourcesRepository = resourcesRepository;
        this.historyRepository = historyRepository;
    }

    public List<Resource> buscarInteligente(String q,
                                            Integer subjectId,
                                            Integer topicId,
                                            String nivel,
                                            String tipo,
                                            Integer usuarioId) {

        // 1) Búsqueda normal con tu JPQL
        List<Resource> base = resourcesRepository.buscarRecursos(q, subjectId, topicId, nivel, tipo);

        // 2) Reordenar usando historial (popularidad + personalización)
        base.sort(Comparator.comparingLong(r -> {
            Long global = historyRepository.contarPorRecurso(r.getId());
            Long personal = (usuarioId != null)
                    ? historyRepository.contarPorUsuarioYRecurso(usuarioId, r.getId())
                    : 0L;
            // peso 2 para clicks del usuario, 1 para clicks globales
            return -(global + 2 * personal); // negativo para orden descendente
        }));

        return base;
    }
}
