package org.example.controler;

import org.example.repository.modelo.Resource;
import org.example.service.IntelligentSearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/busqueda")
@CrossOrigin(origins = "*")
public class IntelligentSearchController {

    private final IntelligentSearchService intelligentSearchService;

    public IntelligentSearchController(IntelligentSearchService intelligentSearchService) {
        this.intelligentSearchService = intelligentSearchService;
    }

    // GET /api/busqueda/inteligente?q=...&subjectId=...&topicId=...&nivel=...&tipo=PAPER&usuarioId=1
    @GetMapping("/inteligente")
    public List<Resource> buscarInteligente(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Integer subjectId,
            @RequestParam(required = false) Integer topicId,
            @RequestParam(required = false) String nivel,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) Integer usuarioId

    ) {
        return intelligentSearchService.buscarInteligente(q, subjectId, topicId, nivel, tipo, usuarioId);
    }
}
