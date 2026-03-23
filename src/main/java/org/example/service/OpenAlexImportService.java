package org.example.service;

import org.example.dto.OpenAlexPaperDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class OpenAlexImportService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://api.openalex.org/works";

    // Solo Ingeniería (fields/22) y Ciencia de Materiales (fields/25)
    private static final String FIELD_FILTER = "primary_topic.field.id:fields/25|fields/22";

    // Construye URL con search + per_page + page + filter
    private String buildUrlWithFilter(String query, int perPage, int page) {
        String base = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .queryParam("search", query)
                .queryParam("per_page", perPage)
                .queryParam("page", page)
                .build()
                .encode()
                .toUriString();

        // Añadimos filtro sin codificar el '|'
        return base + "&filter=" + FIELD_FILTER;
    }

    // Devuelve JSON completo (results + meta)
    public Map<String, Object> obtenerRespuestaOpenAlex(String query, int perPage, int page) {
        String url = buildUrlWithFilter(query, perPage, page);
        System.out.println("URL OpenAlex PAGINADO = " + url);

        try {
            return restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            System.out.println("Error llamando a OpenAlex (PAGINADO): " + e.getMessage());
            e.printStackTrace();
            return Map.of("results", List.of(), "meta", Map.of());
        }
    }

    // total_count si viene en meta.count
    public long obtenerTotal(Map<String, Object> respuesta) {
        if (respuesta == null) return 0;

        Object metaObj = respuesta.get("meta");
        if (!(metaObj instanceof Map<?, ?> meta)) return 0;

        Object totalObj = meta.get("count");
        if (totalObj instanceof Number n) return n.longValue();

        return 0;
    }

    // Construye DTOs para cards desde results raw
    public List<OpenAlexPaperDto> construirCardsDesdeResults(List<Map<String, Object>> results) {
        List<OpenAlexPaperDto> cards = new ArrayList<>();

        for (Map<String, Object> work : results) {

            String title = (String) work.getOrDefault("display_name", work.get("title"));

            Integer year = null;
            Object yearObj = work.get("publication_year");
            if (yearObj instanceof Number n) {
                year = n.intValue();
            }

            String doi = null;
            Object doiObj = work.get("doi");
            if (doiObj instanceof String s) {
                doi = s;
            }

            String landing = null;
            String pdf = null;

            // En OpenAlex a veces viene en primary_location
            Object primaryLocationObj = work.get("primary_location");
            if (primaryLocationObj instanceof Map<?, ?> loc) {
                Object landingObj = loc.get("landing_page_url");
                Object pdfObj = loc.get("pdf_url");
                if (landingObj instanceof String s) landing = s;
                if (pdfObj instanceof String s) pdf = s;
            }

            // Si no viene en primary_location, a veces viene en best_oa_location
            if (pdf == null) {
                Object bestOaObj = work.get("best_oa_location");
                if (bestOaObj instanceof Map<?, ?> bestOa) {
                    Object pdfUrlObj = bestOa.get("pdf_url");
                    if (pdfUrlObj instanceof String s && !s.isEmpty()) pdf = s;
                }
            }

            cards.add(new OpenAlexPaperDto(title, year, doi, landing, pdf));
        }

        return cards;
    }
}
