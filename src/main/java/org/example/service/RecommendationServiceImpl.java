package org.example.service;

import org.example.dto.RecommendationItemDto;
import org.example.dto.RecommendationResponseDto;
import org.example.repository.IHistoryRepository;
import org.example.repository.IResourcesRepository;
import org.example.repository.modelo.Resource;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RecommendationServiceImpl implements IRecommendationService {

    private final IHistoryRepository historyRepository;
    private final IResourcesRepository resourcesRepository;

    public RecommendationServiceImpl(IHistoryRepository historyRepository,
                                     IResourcesRepository resourcesRepository) {
        this.historyRepository = historyRepository;
        this.resourcesRepository = resourcesRepository;
    }

    @Override
    public RecommendationResponseDto recomendar(Integer usuarioId, Integer n, Double epsilon) {

        int topLimit = 50;
        int N = (n == null) ? 10 : Math.min(Math.max(n, 1), 30);
        double eps = (epsilon == null) ? 0.2 : Math.min(Math.max(epsilon, 0.0), 0.9);

        List<RecommendationItemDto> userTop = new ArrayList<>();
        Set<String> userKeys = new HashSet<>();

        // 1) EXPLOTACIÓN: top del usuario (historial personal)
        for (Object[] row : historyRepository.aggInternosUsuario(usuarioId, topLimit)) {
            Integer recursoId = (Integer) row[0];
            Double avg = (Double) row[1];
            Long cnt = (Long) row[2];

            Resource r = resourcesRepository.buscarPorId(recursoId);
            if (r == null) continue;

            RecommendationItemDto dto = new RecommendationItemDto();
            dto.setFuente("INTERNO");
            dto.setTitulo(r.getTitulo());
            dto.setTipo(r.getTipo());
            dto.setNivel(r.getNivel());
            dto.setAnio(r.getAnio());

            String url = r.getUrlArchivo();
            dto.setUrl((url == null || url.isBlank()) ? "Sin archivo" : url);

            dto.setScore(avg);
            dto.setClicks(cnt);

            String key = "INTERNO|" + recursoId;
            userKeys.add(key);
            userTop.add(dto);
        }

        for (Object[] row : historyRepository.aggExternosUsuario(usuarioId, topLimit)) {
            String url = (String) row[0];
            String title = (String) row[1];
            Integer year = (Integer) row[2];
            Double avg = (Double) row[3];
            Long cnt = (Long) row[4];

            if (url == null || url.isBlank()) continue;

            RecommendationItemDto dto = new RecommendationItemDto();
            dto.setFuente("OPENALEX");
            dto.setTitulo(title);
            dto.setAnio(year);
            dto.setUrl(url);
            dto.setScore(avg);
            dto.setClicks(cnt);

            String key = "OPENALEX|" + url;
            userKeys.add(key);
            userTop.add(dto);
        }

        userTop.sort((a, b) -> Double.compare(
                safeDouble(b.getScore()),
                safeDouble(a.getScore())
        ));

        // 2) EXPLORACIÓN: populares globales que el usuario no ha visto
        List<RecommendationItemDto> globalPool = new ArrayList<>();

        for (Object[] row : historyRepository.aggInternosGlobal(topLimit)) {
            Integer recursoId = (Integer) row[0];
            Double avg = (Double) row[1];
            Long cnt = (Long) row[2];

            String key = "INTERNO|" + recursoId;
            if (userKeys.contains(key)) continue;

            Resource r = resourcesRepository.buscarPorId(recursoId);
            if (r == null) continue;

            RecommendationItemDto dto = new RecommendationItemDto();
            dto.setFuente("INTERNO");
            dto.setTitulo(r.getTitulo());
            dto.setTipo(r.getTipo());
            dto.setNivel(r.getNivel());
            dto.setAnio(r.getAnio());

            String url = r.getUrlArchivo();
            dto.setUrl((url == null || url.isBlank()) ? "Sin archivo" : url);

            dto.setScore(avg);
            dto.setClicks(cnt);

            globalPool.add(dto);
        }

        for (Object[] row : historyRepository.aggExternosGlobal(topLimit)) {
            String url = (String) row[0];
            String title = (String) row[1];
            Integer year = (Integer) row[2];
            Double avg = (Double) row[3];
            Long cnt = (Long) row[4];

            if (url == null || url.isBlank()) continue;

            String key = "OPENALEX|" + url;
            if (userKeys.contains(key)) continue;

            RecommendationItemDto dto = new RecommendationItemDto();
            dto.setFuente("OPENALEX");
            dto.setTitulo(title);
            dto.setAnio(year);
            dto.setUrl(url);
            dto.setScore(avg);
            dto.setClicks(cnt);

            globalPool.add(dto);
        }

        // 3) BANDIT epsilon-greedy
        int exploreCount = (int) Math.round(N * eps);
        int exploitCount = N - exploreCount;

        List<RecommendationItemDto> out = new ArrayList<>();

        // explotación
        for (int i = 0; i < Math.min(exploitCount, userTop.size()); i++) {
            out.add(userTop.get(i));
        }

        // exploración aleatoria
        Collections.shuffle(globalPool, new Random());
        for (int i = 0; i < Math.min(exploreCount, globalPool.size()); i++) {
            RecommendationItemDto dto = globalPool.get(i);
            if (!contiene(out, dto)) out.add(dto);
        }

        // 4) completar si faltan resultados
        if (out.size() < N) {
            for (RecommendationItemDto dto : userTop) {
                if (out.size() >= N) break;
                if (!contiene(out, dto)) out.add(dto);
            }
        }

        if (out.size() < N) {
            for (RecommendationItemDto dto : globalPool) {
                if (out.size() >= N) break;
                if (!contiene(out, dto)) out.add(dto);
            }
        }

        // 5) fallback final: recursos internos recientes si aún no hay suficientes
        if (out.size() < N) {
            List<Resource> recientes = resourcesRepository.buscarRecursosPopulares(null, null);
            for (Resource r : recientes) {
                if (out.size() >= N) break;

                RecommendationItemDto dto = new RecommendationItemDto();
                dto.setFuente("INTERNO");
                dto.setTitulo(r.getTitulo());
                dto.setTipo(r.getTipo());
                dto.setNivel(r.getNivel());
                dto.setAnio(r.getAnio());
                dto.setUrl((r.getUrlArchivo() == null || r.getUrlArchivo().isBlank())
                        ? "Sin archivo"
                        : r.getUrlArchivo());
                dto.setScore(0.0);
                dto.setClicks(0L);

                if (!contiene(out, dto)) out.add(dto);
            }
        }

        return new RecommendationResponseDto(out);
    }

    private boolean contiene(List<RecommendationItemDto> list, RecommendationItemDto dto) {
        String key = buildKey(dto);
        for (RecommendationItemDto x : list) {
            if (buildKey(x).equals(key)) return true;
        }
        return false;
    }

    private String buildKey(RecommendationItemDto dto) {
        String fuente = dto.getFuente() == null ? "" : dto.getFuente();
        String url = dto.getUrl() == null ? "" : dto.getUrl();
        String titulo = dto.getTitulo() == null ? "" : dto.getTitulo();
        return fuente + "|" + url + "|" + titulo;
    }

    private double safeDouble(Double value) {
        return value == null ? 0.0 : value;
    }
}