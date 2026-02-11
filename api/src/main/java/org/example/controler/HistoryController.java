package org.example.controler;

import org.example.dto.ClickRequest;
import org.example.dto.HistoryPageDto;
import org.example.service.IHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/historial")
@CrossOrigin(origins = "*")
public class HistoryController {

    private final IHistoryService historyService;

    public HistoryController(IHistoryService historyService) {
        this.historyService = historyService;
    }

    // ✅ registra click (interno u OpenAlex)
    @PostMapping("/click")
    public ResponseEntity<Void> registrarClick(@RequestBody ClickRequest request) {

        // ✅ Normaliza fuente (si viene null)
        if (request.getFuente() == null || request.getFuente().isBlank()) {
            request.setFuente("INTERNO");
        }

        // ✅ Validación mínima para evitar inserts rotos
        if ("OPENALEX".equalsIgnoreCase(request.getFuente())) {
            if (request.getUrl() == null || request.getUrl().isBlank()) {
                return ResponseEntity.badRequest().build();
            }
            if (request.getTitulo() == null || request.getTitulo().isBlank()) {
                return ResponseEntity.badRequest().build();
            }
        } else {
            if (request.getRecursoId() == null) {
                return ResponseEntity.badRequest().build();
            }
        }

        historyService.registrarClick(request);
        return ResponseEntity.ok().build();
    }

    // ✅ listar paginado por usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<HistoryPageDto> listarPorUsuario(
            @PathVariable Integer usuarioId,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        return ResponseEntity.ok(historyService.listarPorUsuario(usuarioId, page, size));
    }
}
