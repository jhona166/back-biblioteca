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

        // 1) Explotación: top del usuario
        List<RecommendationItemDto> userTop = new ArrayList<>();
        Set<String> userKeys = new HashSet<>();

        // internos usuario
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

            // ✅ CORREGIDO (antes getUrl_archivo)
            String url = r.getUrlArchivo();
            dto.setUrl((url == null || url.isBlank()) ? "Sin archivo" : url);

            dto.setScore(avg);
            dto.setClicks(cnt);

            String k = "INTERNO|" + recursoId;
            userKeys.add(k);
            userTop.add(dto);
        }

        // externos usuario
        for (Object[] row : historyRepository.aggExternosUsuario(usuarioId, topLimit)) {
            String url = (String) row[0];
            String title = (String) row[1];
            Integer year = (Integer) row[2];
            Double avg = (Double) row[3];
            Long cnt = (Long) row[4];

            if (url == null) continue;

            RecommendationItemDto dto = new RecommendationItemDto();
            dto.setFuente("OPENALEX");
            dto.setTitulo(title);
            dto.setAnio(year);
            dto.setUrl(url);
            dto.setScore(avg);
            dto.setClicks(cnt);

            String k = "OPENALEX|" + url;
            userKeys.add(k);
            userTop.add(dto);
        }

        // Ordena explotación por score desc
        userTop.sort((a, b) -> Double.compare(
                (b.getScore() == null ? 0 : b.getScore()),
                (a.getScore() == null ? 0 : a.getScore())
        ));

        // 2) Exploración: populares globales (que NO estén en userTop)
        List<RecommendationItemDto> globalPool = new ArrayList<>();

        for (Object[] row : historyRepository.aggInternosGlobal(topLimit)) {
            Integer recursoId = (Integer) row[0];
            Double avg = (Double) row[1];
            Long cnt = (Long) row[2];

            String k = "INTERNO|" + recursoId;
            if (userKeys.contains(k)) continue;

            Resource r = resourcesRepository.buscarPorId(recursoId);
            if (r == null) continue;

            RecommendationItemDto dto = new RecommendationItemDto();
            dto.setFuente("INTERNO");
            dto.setTitulo(r.getTitulo());
            dto.setTipo(r.getTipo());
            dto.setNivel(r.getNivel());
            dto.setAnio(r.getAnio());

            // ✅ CORREGIDO (antes getUrl_archivo)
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

            if (url == null) continue;

            String k = "OPENALEX|" + url;
            if (userKeys.contains(k)) continue;

            RecommendationItemDto dto = new RecommendationItemDto();
            dto.setFuente("OPENALEX");
            dto.setTitulo(title);
            dto.setAnio(year);
            dto.setUrl(url);
            dto.setScore(avg);
            dto.setClicks(cnt);

            globalPool.add(dto);
        }

        // 3) Bandit epsilon-greedy
        int exploreCount = (int) Math.round(N * eps);
        int exploitCount = N - exploreCount;

        List<RecommendationItemDto> out = new ArrayList<>();

        // explotación: top del usuario
        for (int i = 0; i < Math.min(exploitCount, userTop.size()); i++) {
            out.add(userTop.get(i));
        }

        // exploración: random de pool global
        Collections.shuffle(globalPool, new Random());
        for (int i = 0; i < Math.min(exploreCount, globalPool.size()); i++) {
            out.add(globalPool.get(i));
        }

        // fallback: si no alcanzó N, completa con lo que haya
        if (out.size() < N) {
            for (RecommendationItemDto dto : userTop) {
                if (out.size() >= N) break;
                if (!contiene(out, dto)) out.add(dto);
            }
            for (RecommendationItemDto dto : globalPool) {
                if (out.size() >= N) break;
                if (!contiene(out, dto)) out.add(dto);
            }
        }

        return new RecommendationResponseDto(out);
    }

    private boolean contiene(List<RecommendationItemDto> list, RecommendationItemDto dto) {
        String k = (dto.getFuente() == null ? "" : dto.getFuente()) + "|" + (dto.getUrl() == null ? "" : dto.getUrl());
        for (RecommendationItemDto x : list) {
            String k2 = (x.getFuente() == null ? "" : x.getFuente()) + "|" + (x.getUrl() == null ? "" : x.getUrl());
            if (k.equals(k2)) return true;
        }
        return false;
    }
}