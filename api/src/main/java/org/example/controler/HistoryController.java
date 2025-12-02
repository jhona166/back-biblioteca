package org.example.controler;

import org.example.dto.ClickRequest;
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

    // POST /api/historial/click
    @PostMapping("/click")
    public ResponseEntity<Void> registrarClick(@RequestBody ClickRequest body) {
        historyService.registrarClick(
                body.getUsuarioId(),
                body.getRecursoId(),
                body.getQuery(),
                body.getRelevancia()
        );
        return ResponseEntity.ok().build();
    }

    // DTO del body
   //Es posible que el DTO vaya en este mismo archivo pero con static
}
