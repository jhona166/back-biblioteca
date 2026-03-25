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

    @Column(name = "rec_url_archivo", length = 2048)
    @JsonAlias({"url_archivo", "urlArchivo", "urlArchvio", "url_archvio"})
    private String urlArchivo;

    @Column(name = "rec_url", columnDefinition = "TEXT")
    @JsonAlias({"url"})
    private String url;

    @Column(name = "rec_doi", length = 500)
    @JsonAlias({"doi"})
    private String doi;

    @Column(name = "rec_pdf_url", columnDefinition = "TEXT")
    @JsonAlias({"pdfUrl", "pdf_url", "urlPdf"})
    private String pdfUrl;

    @Column(name = "rec_landing_page_url", columnDefinition = "TEXT")
    @JsonAlias({"landingPageUrl", "landing_page_url", "landingUrl"})
    private String landingPageUrl;

    @Column(name = "rec_openalex_url", columnDefinition = "TEXT")
    @JsonAlias({"openalexUrl", "openalex_url", "urlOpenAlex"})
    private String openalexUrl;

    @Column(name = "rec_fuente", length = 50)
    private String fuente;

    @Column(name = "rec_idioma", length = 10)
    private String idioma = "ES";

    @Column(name = "rec_creado_por")
    @JsonAlias({"creador_por", "creadorPor"})
    private Integer creadorPor;

    @Column(name = "rec_created_at", nullable = false)
    private LocalDateTime createdAt;

    public Resource() {
    }

    public Resource(Integer subjectId, Integer topicId, String titulo, String tipo,
                    String nivel, String autores, Integer anio, String resumen,
                    String urlArchivo, String url, String doi, String pdfUrl,
                    String landingPageUrl, String openalexUrl, String fuente,
                    String idioma, Integer creadorPor) {
        this.subjectId = subjectId;
        this.topicId = topicId;
        this.titulo = titulo;
        this.tipo = tipo;
        this.nivel = nivel;
        this.autores = autores;
        this.anio = anio;
        this.resumen = resumen;
        this.urlArchivo = urlArchivo;
        this.url = url;
        this.doi = doi;
        this.pdfUrl = pdfUrl;
        this.landingPageUrl = landingPageUrl;
        this.openalexUrl = openalexUrl;
        this.fuente = fuente;
        this.idioma = idioma;
        this.creadorPor = creadorPor;
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();

        if (this.titulo == null || this.titulo.isBlank()) {
            this.titulo = "Sin título";
        }

        if (this.tipo == null || this.tipo.isBlank()) {
            this.tipo = "PAPER";
        }

        if (this.fuente == null || this.fuente.isBlank()) {
            this.fuente = "INTERNO";
        }

        if (this.urlArchivo == null || this.urlArchivo.isBlank()) {
            this.urlArchivo = "Sin archivo";
        }

        if (this.idioma == null || this.idioma.isBlank()) {
            this.idioma = "ES";
        }
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Integer subjectId) {
        this.subjectId = subjectId;
    }

    public Integer getTopicId() {
        return topicId;
    }

    public void setTopicId(Integer topicId) {
        this.topicId = topicId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getAutores() {
        return autores;
    }

    public void setAutores(String autores) {
        this.autores = autores;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public void setUrlArchivo(String urlArchivo) {
        this.urlArchivo = urlArchivo;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDoi() {
        return doi;
    }

    public void setDoi(String doi) {
        this.doi = doi;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public String getLandingPageUrl() {
        return landingPageUrl;
    }

    public void setLandingPageUrl(String landingPageUrl) {
        this.landingPageUrl = landingPageUrl;
    }

    public String getOpenalexUrl() {
        return openalexUrl;
    }

    public void setOpenalexUrl(String openalexUrl) {
        this.openalexUrl = openalexUrl;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getCreadorPor() {
        return creadorPor;
    }

    public void setCreadorPor(Integer creadorPor) {
        this.creadorPor = creadorPor;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}