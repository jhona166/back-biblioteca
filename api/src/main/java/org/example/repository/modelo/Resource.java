package org.example.repository.modelo;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "recursos")
public class Resource {

    @Id
    @GeneratedValue(generator = "seq_recurso", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "seq_recurso", sequenceName = "seq_recurso", allocationSize = 1)
    @Column(name = "rec_id")
    private Integer id;

    @Column(name = "rec_subject_id")
    @JsonAlias({"subject_id", "subjectId"})
    private Integer subjectId;

    @Column(name = "rec_topic_id")
    @JsonAlias({"topic_id", "topicId"})
    private Integer topicId;

    @Column(name = "rec_titulo", nullable = false, length = 1500)
    private String titulo;

    @Column(name = "rec_tipo", nullable = false, length = 30)
    private String tipo;

    @Column(name = "rec_nivel", length = 20)
    private String nivel;

    @Column(name = "rec_autores", length = 1500)
    private String autores;

    @Column(name = "rec_anio")
    private Integer anio;

    @Column(name = "rec_resumen", columnDefinition = "TEXT")
    private String resumen;

    // ✅ clave: el frontend manda urlArchivo / url_archivo / pdfUrl
    @Column(name = "rec_url_archivo", nullable = false, length = 2048)
    @JsonAlias({"url_archivo", "urlArchivo", "pdfUrl", "urlArchvio", "url_archvio"})
    private String urlArchivo;

    @Column(name = "rec_idioma", length = 10)
    private String idioma = "ES";

    @Column(name = "rec_creado_por")
    @JsonAlias({"creador_por", "creadorPor"})
    private Integer creadorPor;

    @Column(name = "rec_created_at", nullable = false)
    private LocalDateTime createdAt;

    public Resource() {}

    public Resource(Integer subjectId, Integer topicId, String titulo, String tipo,
                    String nivel, String autores, Integer anio, String resumen,
                    String urlArchivo, String idioma, Integer creadorPor) {

        this.subjectId = subjectId;
        this.topicId = topicId;
        this.titulo = titulo;
        this.tipo = tipo;
        this.nivel = nivel;
        this.autores = autores;
        this.anio = anio;
        this.resumen = resumen;
        this.urlArchivo = urlArchivo;
        this.idioma = idioma;
        this.creadorPor = creadorPor;
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        // fallback para evitar NOT NULL si llega vacío
        if (this.urlArchivo == null || this.urlArchivo.isBlank()) {
            this.urlArchivo = "Sin archivo";
        }
        if (this.titulo == null || this.titulo.isBlank()) {
            this.titulo = "Sin título";
        }
        if (this.tipo == null || this.tipo.isBlank()) {
            this.tipo = "PAPER";
        }
    }

    // ==== GETTERS & SETTERS ====

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getSubjectId() { return subjectId; }
    public void setSubjectId(Integer subjectId) { this.subjectId = subjectId; }

    public Integer getTopicId() { return topicId; }
    public void setTopicId(Integer topicId) { this.topicId = topicId; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public String getAutores() { return autores; }
    public void setAutores(String autores) { this.autores = autores; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public String getResumen() { return resumen; }
    public void setResumen(String resumen) { this.resumen = resumen; }

    public String getUrlArchivo() { return urlArchivo; }
    public void setUrlArchivo(String urlArchivo) { this.urlArchivo = urlArchivo; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public Integer getCreadorPor() { return creadorPor; }
    public void setCreadorPor(Integer creadorPor) { this.creadorPor = creadorPor; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}