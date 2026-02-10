package org.example.controler;

import org.example.dto.OpenAlexPaperDto;
import org.example.service.OpenAlexImportService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/openalex")
@CrossOrigin(origins = "*")
public class OpenAlexController {

    private final OpenAlexImportService openAlexImportService;

    public OpenAlexController(OpenAlexImportService openAlexImportService) {
        this.openAlexImportService = openAlexImportService;
    }

    /**
     * ✅ CARGAR MÁS: 20 en 20, hasta 100 (máximo 5 páginas)
     * GET /api/openalex/cards-paged?q=materials&page=1
     */
    @GetMapping("/cards-paged")
    public Map<String, Object> verCardsPaginadas(
            @RequestParam String q,
            @RequestParam(defaultValue = "1") int page
    ) {
        int perPage = 20;

        if (page < 1) page = 1;

        int maxPages = 5; // 20 * 5 = 100
        if (page > maxPages) page = maxPages;

        Map<String, Object> raw = openAlexImportService.obtenerRespuestaOpenAlex(q, perPage, page);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> results =
                (List<Map<String, Object>>) raw.getOrDefault("results", List.of());

        List<OpenAlexPaperDto> items =
                openAlexImportService.construirCardsDesdeResults(results);

        long total = openAlexImportService.obtenerTotal(raw);

        // ✅ cap total a 100 (tu requerimiento)
        long cappedTotal = (total > 0) ? Math.min(total, 100) : 100;

        // ✅ regla simple para "hay siguiente"
        boolean hasNext = page < maxPages && items.size() == perPage;
        if (total > 0) {
            hasNext = (page * (long) perPage) < cappedTotal;
        }

        Map<String, Object> resp = new HashMap<>();
        resp.put("items", items);
        resp.put("page", page);
        resp.put("perPage", perPage);
        resp.put("total", cappedTotal);
        resp.put("hasNext", hasNext);
        resp.put("maxPages", maxPages);

        return resp;
    }
}
