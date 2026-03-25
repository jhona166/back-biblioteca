package org.example.controler;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
    private final ObjectMapper objectMapper = new ObjectMapper();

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
                    "raw", respuesta == null ? "" : respuesta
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
        String tipo = safe(request.getTipo());
        Integer cantidad = request.getCantidad() == null ? 5 : request.getCantidad();

        return """
                Genera %d preguntas académicas en español sobre el tema "%s".
                Área: %s.
                Subárea: %s.
                Dificultad: %s.
                Tipo: %s.

                Debes responder ÚNICAMENTE con JSON válido.
                No agregues texto antes del JSON.
                No agregues texto después del JSON.
                No escribas explicaciones.
                No uses markdown.
                No uses bloques ```json.
                No enumeres con 1., 2., 3.
                No pongas títulos.
                No pongas comentarios.

                Debes devolver EXACTAMENTE un arreglo JSON con esta estructura:
                [
                  {
                    "enunciado": "Pregunta 1",
                    "respuesta": "Respuesta 1"
                  },
                  {
                    "enunciado": "Pregunta 2",
                    "respuesta": "Respuesta 2"
                  }
                ]

                Todas las preguntas deben ir como objetos separados dentro del arreglo.
                Todas deben tener "enunciado" y "respuesta".
                """.formatted(cantidad, tema, area, subarea, nivel, tipo);
    }

    private String safe(String s) {
        return s == null ? "" : s.trim();
    }

    private List<PreguntaGeneradaDto> parsearPreguntas(String texto) {
        if (texto == null || texto.isBlank()) {
            return Collections.emptyList();
        }

        String limpio = limpiarRespuesta(texto);

        // intento 1: arreglo JSON puro
        try {
            if (limpio.startsWith("[")) {
                PreguntaGeneradaDto[] arr = objectMapper.readValue(limpio, PreguntaGeneradaDto[].class);
                return normalizarLista(Arrays.asList(arr));
            }
        } catch (Exception ignored) {
        }

        // intento 2: objeto con propiedad preguntas
        try {
            if (limpio.startsWith("{")) {
                JsonNode node = objectMapper.readTree(limpio);

                if (node.has("preguntas") && node.get("preguntas").isArray()) {
                    List<PreguntaGeneradaDto> lista = new ArrayList<>();

                    for (JsonNode p : node.get("preguntas")) {
                        lista.add(new PreguntaGeneradaDto(
                                leerTextoPregunta(p, "enunciado", "pregunta", "texto"),
                                leerTextoPregunta(p, "respuesta", "answer", "solucion", "explicacion")
                        ));
                    }

                    return normalizarLista(lista);
                }
            }
        } catch (Exception ignored) {
        }

        // intento 3: extraer primer bloque [ ... ]
        try {
            String bloqueArray = extraerBloqueArray(limpio);
            if (bloqueArray != null) {
                PreguntaGeneradaDto[] arr = objectMapper.readValue(bloqueArray, PreguntaGeneradaDto[].class);
                return normalizarLista(Arrays.asList(arr));
            }
        } catch (Exception ignored) {
        }

        // intento 4: extraer objetos JSON sueltos { ... } { ... }
        try {
            List<String> objetos = extraerObjetosJson(limpio);
            if (!objetos.isEmpty()) {
                List<PreguntaGeneradaDto> lista = new ArrayList<>();

                for (String obj : objetos) {
                    JsonNode p = objectMapper.readTree(obj);
                    lista.add(new PreguntaGeneradaDto(
                            leerTextoPregunta(p, "enunciado", "pregunta", "texto"),
                            leerTextoPregunta(p, "respuesta", "answer", "solucion", "explicacion")
                    ));
                }

                return normalizarLista(lista);
            }
        } catch (Exception ignored) {
        }

        // intento 5: texto plano por líneas
        List<PreguntaGeneradaDto> lista = new ArrayList<>();
        String[] bloques = limpio.split("\\n(?=\\d+[\\)\\.\\-]|Pregunta\\s+\\d+:?)");

        for (String b : bloques) {
            String enunciado = b.trim()
                    .replaceFirst("^\\d+[\\)\\.\\-]\\s*", "")
                    .replaceFirst("(?i)^pregunta\\s+\\d+:?\\s*", "")
                    .trim();

            if (!enunciado.isBlank()) {
                lista.add(new PreguntaGeneradaDto(enunciado, ""));
            }
        }

        if (lista.isEmpty()) {
            lista.add(new PreguntaGeneradaDto(limpio, ""));
        }

        return normalizarLista(lista);
    }

    private String limpiarRespuesta(String texto) {
        String limpio = texto == null ? "" : texto.trim();

        if (limpio.startsWith("```json")) {
            limpio = limpio.substring(7).trim();
        }

        if (limpio.startsWith("```")) {
            limpio = limpio.substring(3).trim();
        }

        if (limpio.endsWith("```")) {
            limpio = limpio.substring(0, limpio.length() - 3).trim();
        }

        limpio = limpio.replaceFirst("^\\s*\\d+\\.\\s*", "");

        return limpio.trim();
    }

    private String extraerBloqueArray(String texto) {
        int ini = texto.indexOf('[');
        int fin = texto.lastIndexOf(']');

        if (ini >= 0 && fin > ini) {
            return texto.substring(ini, fin + 1).trim();
        }

        return null;
    }

    private List<String> extraerObjetosJson(String texto) {
        List<String> objetos = new ArrayList<>();

        StringBuilder buffer = new StringBuilder();
        int depth = 0;
        boolean inString = false;
        boolean escape = false;

        for (int i = 0; i < texto.length(); i++) {
            char ch = texto.charAt(i);

            if (escape) {
                if (depth > 0) buffer.append(ch);
                escape = false;
                continue;
            }

            if (ch == '\\') {
                if (depth > 0) buffer.append(ch);
                if (inString) escape = true;
                continue;
            }

            if (ch == '"') {
                if (depth > 0) buffer.append(ch);
                inString = !inString;
                continue;
            }

            if (!inString && ch == '{') {
                depth++;
                buffer.append(ch);
                continue;
            }

            if (!inString && ch == '}') {
                if (depth > 0) buffer.append(ch);
                depth--;

                if (depth == 0 && !buffer.toString().isBlank()) {
                    objetos.add(buffer.toString());
                    buffer.setLength(0);
                }
                continue;
            }

            if (depth > 0) {
                buffer.append(ch);
            }
        }

        return objetos;
    }

    private String leerTextoPregunta(JsonNode node, String... campos) {
        for (String campo : campos) {
            JsonNode v = node.get(campo);
            if (v != null && !v.isNull()) {
                String texto = v.asText("").trim();
                if (!texto.isBlank()) {
                    return texto;
                }
            }
        }
        return "";
    }

    private List<PreguntaGeneradaDto> normalizarLista(List<PreguntaGeneradaDto> entrada) {
        List<PreguntaGeneradaDto> salida = new ArrayList<>();

        for (PreguntaGeneradaDto p : entrada) {
            if (p == null) continue;

            String enunciado = p.getEnunciado() == null ? "" : p.getEnunciado().trim();
            String respuesta = p.getRespuesta() == null ? "" : p.getRespuesta().trim();

            if (!enunciado.isBlank()) {
                salida.add(new PreguntaGeneradaDto(enunciado, respuesta));
            }
        }

        return salida;
    }

    public static class GenerarPreguntasRequest {
        private Integer areaId;
        private Integer espId;
        private String areaNombre;
        private String espNombre;
        private String tema;
        private Integer cantidad;
        private String nivel;
        private String tipo;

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

        public String getTipo() {
            return tipo;
        }

        public void setTipo(String tipo) {
            this.tipo = tipo;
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