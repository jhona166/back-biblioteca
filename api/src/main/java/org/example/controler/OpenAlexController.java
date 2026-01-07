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


    //1) RESULTADOS FILTRADOS (conceptos del pensum + año)

    @GetMapping("/raw")
    public List<Map<String, Object>> verResultadosFiltrados(
            @RequestParam("q") String q
    ) {
        return openAlexImportService.obtenerResultadosFiltrados(q);
    }


    // 2) CARDS PARA EL FRONTEND
    // ============================================================
    @GetMapping("/cards")
    public List<OpenAlexPaperDto> verCardsFiltradas(
            @RequestParam("q") String q
    ) {
        return openAlexImportService.obtenerCardsFiltradas(q);
    }


    // 3) IMPORTAR RESULTADOS A LA BASE DE DATOS

    @GetMapping("/import")
    public List<Resource> importarDesdeOpenAlex(
            @RequestParam("q") String q,
            @RequestParam("subjectId") Integer subjectId,
            @RequestParam("topicId") Integer topicId,
            @RequestParam("nivel") String nivel,
            @RequestParam("creadorPor") Integer creadorPor
    ) {
        return openAlexImportService.importarDesdeOpenAlex(q, subjectId, topicId, nivel, creadorPor);
    }
}
