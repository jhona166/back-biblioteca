package org.example.repository.modelo;

import java.time.LocalDateTime;

public class PreguntaBanco {

    private Long id;
    private String tema;
    private String nivel;
    private String tipo;
    private String enunciado;
    private String respuesta;

    private Integer areaId;
    private Integer espId;

    private String areaNombre;
    private String espNombre;

    private Integer creadoPor;
    private LocalDateTime creadoAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getEnunciado() { return enunciado; }
    public void setEnunciado(String enunciado) { this.enunciado = enunciado; }

    public String getRespuesta() { return respuesta; }
    public void setRespuesta(String respuesta) { this.respuesta = respuesta; }

    public Integer getAreaId() { return areaId; }
    public void setAreaId(Integer areaId) { this.areaId = areaId; }

    public Integer getEspId() { return espId; }
    public void setEspId(Integer espId) { this.espId = espId; }

    public String getAreaNombre() { return areaNombre; }
    public void setAreaNombre(String areaNombre) { this.areaNombre = areaNombre; }

    public String getEspNombre() { return espNombre; }
    public void setEspNombre(String espNombre) { this.espNombre = espNombre; }

    public Integer getCreadoPor() { return creadoPor; }
    public void setCreadoPor(Integer creadoPor) { this.creadoPor = creadoPor; }

    public LocalDateTime getCreadoAt() { return creadoAt; }
    public void setCreadoAt(LocalDateTime creadoAt) { this.creadoAt = creadoAt; }
}