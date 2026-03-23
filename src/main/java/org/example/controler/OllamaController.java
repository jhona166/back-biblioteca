package org.example.controler;

import jakarta.servlet.http.HttpServletRequest;
import org.example.security.AuthContext;
import org.example.security.AuthUser;
import org.example.service.OllamaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/ollama")
public class OllamaController {

    private final OllamaService ollamaService;

    public OllamaController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    private AuthUser auth(HttpServletRequest req) {
        return (AuthUser) req.getAttribute(AuthContext.REQ_ATTR_USER);
    }

    @PostMapping("/preguntas")
    public ResponseEntity<?> generarPreguntas(
            @RequestBody GenerarPreguntasRequest request,
            HttpServletRequest req
    ) {
        AuthUser au = auth(req);
        if (au == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                    "mensaje", "No autorizado"
            ));
        }

        try {
            String prompt = construirPrompt(request);
            String respuesta = ollamaService.generate(prompt, null);

            List<PreguntaGeneradaDto> preguntas = parsearPreguntas(respuesta);

            return ResponseEntity.ok(Map.of(
                    "preguntas", preguntas,
                    "textoCrudo", respuesta == null ? "" : respuesta
            ));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "mensaje", "No se pudieron generar las preguntas.",
                    "detalle", e.getMessage()
            ));
        }
    }

    private String construirPrompt(GenerarPreguntasRequest request) {
        String area = safe(request.getAreaNombre());
        String subarea = safe(request.getEspNombre());
        String tema = safe(request.getTema());
        String nivel = safe(request.getNivel());
        Integer cantidad = request.getCantidad() == null ? 5 : request.getCantidad();

        return """
                Genera %d preguntas académicas en español sobre el tema "%s".
                Área: %s.
                Subárea: %s.
                Dificultad: %s.

                Devuelve EXCLUSIVAMENTE un JSON válido con esta estructura:
                [
                  {
                    "enunciado": "Pregunta 1",
                    "respuesta": "Respuesta 1"
                  }
                ]

                No agregues explicación adicional fuera del JSON.
                """.formatted(cantidad, tema, area, subarea, nivel);
    }

    private String safe(String s) {
        return s == null ? "" : s.trim();
    }

    private List<PreguntaGeneradaDto> parsearPreguntas(String texto) {
        if (texto == null || texto.isBlank()) {
            return Collections.emptyList();
        }

        String limpio = texto.trim();

        // intento 1: JSON puro
        try {
            com.fasterxml.jackson.databind.ObjectMapper mapper =
                    new com.fasterxml.jackson.databind.ObjectMapper();

            if (limpio.startsWith("[")) {
                PreguntaGeneradaDto[] arr = mapper.readValue(limpio, PreguntaGeneradaDto[].class);
                return Arrays.asList(arr);
            }

            if (limpio.startsWith("{")) {
                com.fasterxml.jackson.databind.JsonNode node = mapper.readTree(limpio);

                if (node.has("preguntas") && node.get("preguntas").isArray()) {
                    List<PreguntaGeneradaDto> lista = new ArrayList<>();
                    for (com.fasterxml.jackson.databind.JsonNode p : node.get("preguntas")) {
                        lista.add(new PreguntaGeneradaDto(
                                p.path("enunciado").asText(""),
                                p.path("respuesta").asText("")
                        ));
                    }
                    return lista;
                }
            }
        } catch (Exception ignored) {
        }

        // intento 2: extraer bloque JSON si Ollama metió texto antes/después
        try {
            int iniArr = limpio.indexOf('[');
            int finArr = limpio.lastIndexOf(']');
            if (iniArr >= 0 && finArr > iniArr) {
                String bloque = limpio.substring(iniArr, finArr + 1);
                com.fasterxml.jackson.databind.ObjectMapper mapper =
                        new com.fasterxml.jackson.databind.ObjectMapper();
                PreguntaGeneradaDto[] arr = mapper.readValue(bloque, PreguntaGeneradaDto[].class);
                return Arrays.asList(arr);
            }
        } catch (Exception ignored) {
        }

        // intento 3: fallback texto plano
        List<PreguntaGeneradaDto> lista = new ArrayList<>();
        String[] bloques = limpio.split("\\n(?=\\d+[\\)\\.\\-]|Pregunta\\s+\\d+:?)");
        for (String b : bloques) {
            String enunciado = b.trim()
                    .replaceFirst("^\\d+[\\)\\.\\-]\\s*", "")
                    .replaceFirst("(?i)^pregunta\\s+\\d+:?\\s*", "");
            if (!enunciado.isBlank()) {
                lista.add(new PreguntaGeneradaDto(enunciado, ""));
            }
        }

        if (lista.isEmpty()) {
            lista.add(new PreguntaGeneradaDto(limpio, ""));
        }

        return lista;
    }

    public static class GenerarPreguntasRequest {
        private Integer areaId;
        private Integer espId;
        private String areaNombre;
        private String espNombre;
        private String tema;
        private Integer cantidad;
        private String nivel;

        public Integer getAreaId() {
            return areaId;
        }

        public void setAreaId(Integer areaId) {
            this.areaId = areaId;
        }

        public Integer getEspId() {
            return espId;
        }

        public void setEspId(Integer espId) {
            this.espId = espId;
        }

        public String getAreaNombre() {
            return areaNombre;
        }

        public void setAreaNombre(String areaNombre) {
            this.areaNombre = areaNombre;
        }

        public String getEspNombre() {
            return espNombre;
        }

        public void setEspNombre(String espNombre) {
            this.espNombre = espNombre;
        }

        public String getTema() {
            return tema;
        }

        public void setTema(String tema) {
            this.tema = tema;
        }

        public Integer getCantidad() {
            return cantidad;
        }

        public void setCantidad(Integer cantidad) {
            this.cantidad = cantidad;
        }

        public String getNivel() {
            return nivel;
        }

        public void setNivel(String nivel) {
            this.nivel = nivel;
        }
    }

    public static class PreguntaGeneradaDto {
        private String enunciado;
        private String respuesta;

        public PreguntaGeneradaDto() {
        }

        public PreguntaGeneradaDto(String enunciado, String respuesta) {
            this.enunciado = enunciado;
            this.respuesta = respuesta;
        }

        public String getEnunciado() {
            return enunciado;
        }

        public void setEnunciado(String enunciado) {
            this.enunciado = enunciado;
        }

        public String getRespuesta() {
            return respuesta;
        }

        public void setRespuesta(String respuesta) {
            this.respuesta = respuesta;
        }
    }
}