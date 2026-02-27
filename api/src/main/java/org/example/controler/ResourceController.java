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
@CrossOrigin(origins = "*")
public class ResourceController {

    private final IResourceService resourceService;
    private final ObjectMapper mapper;

    public ResourceController(IResourceService resourceService) {
        this.resourceService = resourceService;
        this.mapper = new ObjectMapper()
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    // =========================
    // ✅ GUARDAR RECURSO (OpenAlex / Interno)
    // POST /api/recursos
    // =========================
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Resource guardar(@RequestBody JsonNode payload) {

        if (payload != null && payload.isObject()) {
            ObjectNode obj = (ObjectNode) payload;

            // openAlexRaw: objeto -> string JSON
            if (obj.has("openAlexRaw") && obj.get("openAlexRaw").isContainerNode()) {
                obj.put("openAlexRaw", obj.get("openAlexRaw").toString());
            }

            // compatibilidad: url_archivo -> urlArchivo
            if (!obj.has("urlArchivo") && obj.has("url_archivo")) {
                obj.put("urlArchivo", obj.get("url_archivo").asText());
            }

            // compatibilidad: pdfUrl -> urlArchivo
            if (!obj.has("urlArchivo") && obj.has("pdfUrl")) {
                obj.put("urlArchivo", obj.get("pdfUrl").asText());
            }
        }

        Resource recurso = mapper.convertValue(payload, Resource.class);
        return resourceService.guardar(recurso);
    }

    // =========================
    // ✅ OBTENER POR ID
    // GET /api/recursos/{id}
    // =========================
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Resource obtenerPorId(@PathVariable Integer id) {
        // ✅ aquí NO hay Optional; tu service devuelve Resource
        // si no existe, tu repo debe retornar null
        return resourceService.buscarPorId(id);
    }

    // =========================
    // ✅ (OPCIONAL) OBTENER VARIOS POR IDS
    // POST /api/recursos/batch
    // Body: [1,2,3]
    // =========================
    @PostMapping(value = "/batch", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Resource> obtenerPorIds(@RequestBody List<Integer> ids) {
        if (ids == null || ids.isEmpty()) return Collections.emptyList();
        return resourceService.buscarPorIds(ids); // requiere implementación real si lo vas a usar
    }

    // =========================
    // BUSCADOR GENERAL CON FILTROS OPCIONALES
    // /api/recursos/buscar?q=corrosion
    // =========================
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

    // =========================
    // RECURSOS POPULARES
    // /api/recursos/populares?subjectId=1&nivel=INTERMEDIO
    // =========================
    @GetMapping("/populares")
    public List<Resource> buscarRecursosPopulares(
            @RequestParam(required = false) Integer subjectId,
            @RequestParam(required = false) String nivel
    ) {
        return resourceService.buscarRecursosPopulares(subjectId, nivel);
    }
}