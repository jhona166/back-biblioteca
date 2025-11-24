package org.example.controler;

import org.example.repository.modelo.Topic;
import org.example.service.ITopicService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temas")
@CrossOrigin(origins = "*")
public class TopicController {

    private final ITopicService topicService;

    public TopicController(ITopicService topicService) {
        this.topicService = topicService;
    }

    // TEMAS DE UNA ASIGNATURA (por subjectId)
    // /api/temas/por-asignatura/1
    @GetMapping("/por-asignatura/{subjectId}")
    public List<Topic> listarPorAsignatura(@PathVariable Integer subjectId) {
        return topicService.buscarPorAsignatura(subjectId);
    }

    // BUSCAR TEMAS POR NOMBRE
    // /api/temas/por-nombre?nombre=corrosion
    @GetMapping("/por-nombre")
    public List<Topic> buscarPorNombre(@RequestParam String nombre) {
        return topicService.buscarPorNombre(nombre);
    }
}
