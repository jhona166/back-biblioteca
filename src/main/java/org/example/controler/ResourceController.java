package org.example.controler;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.repository.modelo.Resource;
import org.example.service.IResourceService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/recursos")
public class ResourceController {

    private final IResourceService resourceService;
    private final ObjectMapper mapper;

    public ResourceController(IResourceService resourceService) {
        this.resourceService = resourceService;
        this.mapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Resource guardar(@RequestBody JsonNode payload) {

        if (payload != null && payload.isObject()) {
            ObjectNode obj = (ObjectNode) payload;

            if (obj.has("openAlexRaw") && obj.get("openAlexRaw").isContainerNode()) {
                obj.put("openAlexRaw", obj.get("openAlexRaw").toString());
            }

            if (!obj.has("urlArchivo") && obj.has("url_archivo")) {
                obj.put("urlArchivo", obj.get("url_archivo").asText());
            }

            // Importante: NO volver a mapear pdfUrl a urlArchivo
        }

        Resource recurso = mapper.convertValue(payload, Resource.class);
        return resourceService.guardar(recurso);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Resource obtenerPorId(@PathVariable Integer id) {
        return resourceService.buscarPorId(id);
    }

    @PostMapping(value = "/batch", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Resource> obtenerPorIds(@RequestBody List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return Collections.emptyList();
        return resourceService.buscarPorIds(ids);
    }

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

    @GetMapping("/populares")
    public List<Resource> buscarRecursosPopulares(
            @RequestParam(required = false) Integer subjectId,
            @RequestParam(required = false) String nivel
    ) {
        return resourceService.buscarRecursosPopulares(subjectId, nivel);
    }
}