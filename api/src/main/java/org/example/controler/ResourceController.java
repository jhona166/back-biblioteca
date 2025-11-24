package org.example.controler;

import org.example.repository.modelo.Resource;
import org.example.service.IResourceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recursos")
@CrossOrigin(origins = "*")
public class ResourceController {

    private final IResourceService resourceService;

    public ResourceController(IResourceService resourceService) {
        this.resourceService = resourceService;
    }

    // BUSCADOR GENERAL CON FILTROS OPCIONALES
    //
    // Ejemplos:
    // /api/recursos/buscar?q=corrosion
    // /api/recursos/buscar?q=acero&subjectId=1&nivel=BASICO&tipo=PAPER
    //
    @GetMapping("/buscar")
    public List<Resource> buscarRecursos(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Integer subjectId,
            @RequestParam(required = false) Integer topicId,
            @RequestParam(required = false) String nivel,
            @RequestParam(required = false) String tipo
    ) {
        return resourceService.buscarRecursos(q, subjectId, topicId, nivel, tipo);
    }

    // RECURSOS POPULARES O RECIENTES
    //
    // /api/recursos/populares?subjectId=1&nivel=INTERMEDIO
    //
    @GetMapping("/populares")
    public List<Resource> buscarRecursosPopulares(
            @RequestParam(required = false) Integer subjectId,
            @RequestParam(required = false) String nivel
    ) {
        return resourceService.buscarRecursosPopulares(subjectId, nivel);
    }
}
