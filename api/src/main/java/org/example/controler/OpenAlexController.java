package org.example.controler;

import org.example.dto.OpenAlexPaperDto;
import org.example.repository.modelo.Resource;
import org.example.service.OpenAlexImportService;
import org.springframework.web.bind.annotation.*;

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

    // GET /api/openalex/raw?q=nanotechnology
    @GetMapping("/raw")
    public List<Map<String, Object>> verResultadosFiltrados(@RequestParam String q) {
        return openAlexImportService.obtenerResultadosFiltrados(q);
    }

    //** Busca todo lo que encuentre**//
    //** Analizar por la parte de Matematica de los primeros semestres **//
    // GET /api/openalex/raw-simple?q=nanotechnology
    @GetMapping("/raw-simple")
    public List<Map<String, Object>> verResultadosCrudosSimple(@RequestParam String q) {
        return openAlexImportService.obtenerResultadosCrudosSimple(q);
    }


/*
    // 1) NUEVO: ver directamente el arreglo "results" de OpenAlex
    //    Ej: GET /api/openalex/raw?q=nanotechnology
    @GetMapping("/raw")
    public List<Map<String, Object>> verResultadosCrudos(@RequestParam String q) {
        return openAlexImportService.obtenerResultadosCrudos(q);
    }
*/
    // 2) El import que ya tenías (guarda en BD como Resource)
    //    Ej: GET /api/openalex/import?...
    @GetMapping("/import")
    public List<Resource> importarDesdeOpenAlex(
            @RequestParam String q,
            @RequestParam Integer subjectId,
            @RequestParam Integer topicId,
            @RequestParam String nivel,
            @RequestParam Integer creadorPor
    ) {
        return openAlexImportService.importarDesdeOpenAlex(q, subjectId, topicId, nivel, creadorPor);
    }

    @GetMapping("/cards")
    public List<OpenAlexPaperDto> verCardsFiltradas(@RequestParam String q) {
        return openAlexImportService.obtenerCardsFiltradas(q);
    }

}
