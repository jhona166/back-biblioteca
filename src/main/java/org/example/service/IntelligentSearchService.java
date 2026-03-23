package org.example.service;

import org.example.repository.IHistoryRepository;
import org.example.repository.IResourcesRepository;
import org.example.repository.modelo.Resource;
import org.springframework.stereotype.Service;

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

    /**
     * Búsqueda inteligente:
     * 1) Filtra por texto, asignatura, tema, nivel y tipo (JPQL de ResourcesRepositoryImpl).
     * 2) Reordena los resultados combinando:
     *    - Coincidencia de texto en título / resumen.
     *    - Popularidad global del recurso (clics totales).
     *    - Preferencias personales del usuario (clics del usuario).
     */
    public List<Resource> buscarInteligente(String q,
                                            Integer subjectId,
                                            Integer topicId,
                                            String nivel,
                                            String tipo,
                                            Integer usuarioId) {

        // 1) Búsqueda base (filtros + texto)
        List<Resource> base = resourcesRepository.buscarRecursos(q, subjectId, topicId, nivel, tipo);

        String queryLower = (q == null) ? null : q.toLowerCase();
        Integer userIdSafe = (usuarioId == null) ? 0 : usuarioId;

        // 2) Orden híbrido: texto + historial global + historial del usuario
        base.sort((r1, r2) -> {
            double s1 = calcularScore(r1, queryLower, userIdSafe);
            double s2 = calcularScore(r2, queryLower, userIdSafe);
            // descendente
            return Double.compare(s2, s1);
        });

        return base;
    }

    /**
     * Calcula la puntuación total de un recurso:
     *  - textScore: qué tan bien coincide con la query (título y resumen).
     *  - historyScore: clicks globales + clicks del usuario.
     *  Se combinan con un peso: 70% texto, 30% historial.
     */
    private double calcularScore(Resource r, String queryLower, Integer usuarioId) {
        // --- 1) Score por coincidencia de texto ---
        double textScore = 0.0;

        if (queryLower != null && !queryLower.isBlank()) {
            String titulo = safe(r.getTitulo());
            String resumen = safe(r.getResumen());

            if (titulo.contains(queryLower)) {
                textScore += 4.0; // título pesa más
            }
            if (resumen.contains(queryLower)) {
                textScore += 2.0;
            }
        }

        // --- 2) Score por historial ---
        long global = historyRepository.contarPorRecurso(r.getId());
        long personal = (usuarioId != null && usuarioId != 0)
                ? historyRepository.contarPorUsuarioYRecurso(usuarioId, r.getId())
                : 0L;

        // clicks del usuario pesan más que los globales
        double historyScore = global * 1.0 + personal * 2.0;

        // --- 3) Score final: mezcla texto (70%) + historial (30%) ---
        return textScore * 0.7 + historyScore * 0.3;
    }

    private String safe(String s) {
        return (s == null) ? "" : s.toLowerCase();
    }
}
