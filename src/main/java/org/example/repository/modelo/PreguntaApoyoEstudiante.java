package org.example.repository.modelo;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "preguntas_apoyo_estudiante")
public class PreguntaApoyoEstudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pre_id")
    private Integer id;

    @Column(name = "usu_id", nullable = false)
    private Integer usuarioId;

    @Column(name = "area_id")
    private Integer areaId;

    @Column(name = "esp_id")
    private Integer espId;

    @Column(name = "pre_tema", nullable = false, length = 200)
    private String tema;

    @Column(name = "pre_nivel", nullable = false, length = 50)
    private String nivel;

    @Column(name = "pre_tipo", nullable = false, length = 50)
    private String tipo;

    @Column(name = "pre_enunciado", nullable = false, columnDefinition = "text")
    private String pregunta;

    @Column(name = "pre_fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "pre_respuesta", columnDefinition = "text")
    private String respuesta;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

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

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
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

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }
}