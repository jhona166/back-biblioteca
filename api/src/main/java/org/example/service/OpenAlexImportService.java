package org.example.service;

import org.example.dto.OpenAlexPaperDto;
import org.example.repository.IResourcesRepository;
import org.example.repository.modelo.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OpenAlexImportService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://api.openalex.org/works";

    // Solo Ingeniería (fields/22) y Ciencia de Materiales (fields/25)
    private static final String FIELD_FILTER = "primary_topic.field.id:fields/25|fields/22";

    private final IResourcesRepository resourcesRepository;

    public OpenAlexImportService(IResourcesRepository resourcesRepository) {
        this.resourcesRepository = resourcesRepository;
    }

    // ============================
    // Helper: construye URL codificando bien "search" pero dejando el filter intacto
    // ============================
    private String buildUrlWithFilter(String query, int perPage) {
        String base = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .queryParam("search", query)
                .queryParam("per_page", perPage)
                .build()
                .encode()
                .toUriString();

        // Añadimos el filtro sin codificar el '|'
        return base + "&filter=" + FIELD_FILTER;
    }

    // ============================
    // 0) BÚSQUEDA FILTRADA (para cards del frontend)
    // ============================
    public List<Map<String, Object>> obtenerResultadosFiltrados(String query) {

        String url = buildUrlWithFilter(query, 20);
        System.out.println("URL OpenAlex FILTRADO = " + url);

        Map<String, Object> respuesta;
        try {
            respuesta = restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            System.out.println("Error llamando a OpenAlex (FILTRADO): " + e.getMessage());
            e.printStackTrace();
            return List.of(); // no botamos 500, devolvemos lista vacía
        }

        if (respuesta == null || !respuesta.containsKey("results")) {
            System.out.println("respuesta nula o sin 'results' (FILTRADO)");
            return List.of();
        }

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> results =
                (List<Map<String, Object>>) respuesta.get("results");

        System.out.println("FILTRADO results.size() = " + results.size());
        return results;
    }

    // ============================
    // Construir DTOs para las tarjetas del frontend
    // ============================
    public List<OpenAlexPaperDto> obtenerCardsFiltradas(String query) {

        List<Map<String, Object>> results = obtenerResultadosFiltrados(query);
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
            Object primaryLocationObj = work.get("primary_location");
            if (primaryLocationObj instanceof Map<?, ?> loc) {
                Object landingObj = loc.get("landing_page_url");
                Object pdfObj = loc.get("pdf_url");
                if (landingObj instanceof String s) landing = s;
                if (pdfObj instanceof String s) pdf = s;
            }

            cards.add(new OpenAlexPaperDto(title, year, doi, landing, pdf));
        }

        return cards;
    }

    // ============================
    // SOLO PARA PROBAR: sin filtro de field
    // ============================
    public List<Map<String, Object>> obtenerResultadosCrudosSimple(String query) {

        String url = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .queryParam("search", query)
                .queryParam("per_page", 20)
                .build()
                .encode()
                .toUriString();

        System.out.println("URL OpenAlex SIMPLE = " + url);

        Map<String, Object> respuesta;
        try {
            respuesta = restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            System.out.println("Error llamando a OpenAlex (SIMPLE): " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }

        if (respuesta == null || !respuesta.containsKey("results")) {
            System.out.println("respuesta nula o sin 'results' (SIMPLE)");
            return List.of();
        }

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> results =
                (List<Map<String, Object>>) respuesta.get("results");

        System.out.println("SIMPLE results.size() = " + results.size());
        return results;
    }

    // ============================
    // 1) RAW con filtro (reutilizable)
    // ============================
    public List<Map<String, Object>> obtenerResultadosCrudos(String query) {

        String url = buildUrlWithFilter(query, 20);
        System.out.println("URL OpenAlex RAW = " + url);

        Map<String, Object> respuesta;
        try {
            respuesta = restTemplate.getForObject(url, Map.class);
        } catch (Exception e) {
            System.out.println("Error llamando a OpenAlex (RAW): " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }

        if (respuesta == null || !respuesta.containsKey("results")) {
            System.out.println("respuesta nula o sin 'results' (RAW)");
            return List.of();
        }

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> results =
                (List<Map<String, Object>>) respuesta.get("results");

        System.out.println("RAW results.size() = " + results.size());
        return results;
    }

    // ============================
    // 2) Importar a Resource usando los RAW filtrados
    // ============================
    public List<Resource> importarDesdeOpenAlex(String query,
                                                Integer subjectId,
                                                Integer topicId,
                                                String nivel,
                                                Integer creadorPor) {

        List<Map<String, Object>> results = obtenerResultadosCrudos(query);

        if (results.isEmpty()) {
            System.out.println("No hay resultados para importar desde OpenAlex.");
            return List.of();
        }

        List<Resource> recursosGuardados = new ArrayList<>();

        for (Map<String, Object> work : results) {

            String titulo = (String) work.get("display_name");
            if (titulo == null) {
                titulo = (String) work.get("title");
            }

            Integer anio = null;
            Object yearObj = work.get("publication_year");
            if (yearObj instanceof Number n) {
                anio = n.intValue();
            }

            String autores = "";
            Object authorshipsObj = work.get("authorships");
            if (authorshipsObj instanceof List<?> authorshipsList) {
                autores = authorshipsList.stream()
                        .filter(Map.class::isInstance)
                        .map(a -> (Map<String, Object>) a)
                        .map(a -> {
                            Map<String, Object> author = (Map<String, Object>) a.get("author");
                            return author != null ? (String) author.get("display_name") : null;
                        })
                        .filter(n -> n != null && !n.isEmpty())
                        .collect(Collectors.joining(", "));
            }

            String pdfUrl = null;
            Object bestOaObj = work.get("best_oa_location");
            if (bestOaObj instanceof Map<?, ?> bestOa) {
                Object pdfUrlObj = bestOa.get("pdf_url");
                if (pdfUrlObj instanceof String s && !s.isEmpty()) {
                    pdfUrl = s;
                }
            }

            Resource r = new Resource();
            r.setSubject_id(subjectId);
            r.setTopic_id(topicId);
            r.setTitulo(titulo);
            r.setTipo("PAPER");
            r.setNivel(nivel);
            r.setAutores(autores);
            r.setAnio(anio);
            r.setResumen("Importado desde OpenAlex (Ingeniería / Materiales)");
            r.setUrl_archivo(pdfUrl);   // puede ser null
            r.setIdioma("EN");
            r.setCreador_por(creadorPor);

            resourcesRepository.insertar(r);
            recursosGuardados.add(r);
        }

        return recursosGuardados;
    }
}
