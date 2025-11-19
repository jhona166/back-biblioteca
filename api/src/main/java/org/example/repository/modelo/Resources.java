package org.example.repository.modelo;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="recursos")
public class Resources {
    @Id
    @GeneratedValue(generator = "seq_recurso",strategy=GenerationType.SEQUENCE)
    @SequenceGenerator(name="seq_recurso",sequenceName ="seq_recurso", allocationSize = 1)
    @Column(name="rec_id")
    private Integer id;
    @Column(name = "rec_subject_id")
    private Integer subject_id;
    @Column(name = "rec_topic_id")
    private Integer topic_id;
    @Column(name = "rec_titulo", nullable = false, length = 255)
    private String titulo;
    @Column(name = "rec_tipo", nullable = false, length = 30)
    private String tipo;
    @Column(name = "rec_nivel", length = 20)
    private String nivel;
    @Column(name = "rec_autores", length = 255)
    private String autores;
    @Column(name = "rec_anio")
    private Integer anio;
    @Column(name = "rec_resumen", columnDefinition = "TEXT")
    private String resumen;
    @Column(name = "rec_url_archivo", nullable = false, length = 500)
    private String url_archivo;
    @Column(name = "rec_idioma", length = 10)
    private String idioma;
    @Column(name = "rec_creado_por")
    private Integer creador_por;
    @Column(name = "crec_reated_at", nullable = false)
    private LocalDateTime created_at;

    //Constructores
    public Resources() {
    }

    public Resources(Integer id, Integer subject_id, Integer topic_id,
                     String titulo, String tipo, String nivel, String autores,
                     Integer anio, String resumen, String url_archivo,
                     String idioma, Integer creador_por,
                     LocalDateTime created_at) {
        this.id = id;
        this.subject_id = subject_id;
        this.topic_id = topic_id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.nivel = nivel;
        this.autores = autores;
        this.anio = anio;
        this.resumen = resumen;
        this.url_archivo = url_archivo;
        this.idioma = idioma;
        this.creador_por = creador_por;
        this.created_at = created_at;
    }

    //Setters and Getters

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public Integer getCreador_por() {
        return creador_por;
    }

    public void setCreador_por(Integer creador_por) {
        this.creador_por = creador_por;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getUrl_archivo() {
        return url_archivo;
    }

    public void setUrl_archivo(String url_archivo) {
        this.url_archivo = url_archivo;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getAutores() {
        return autores;
    }

    public void setAutores(String autores) {
        this.autores = autores;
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

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getTopic_id() {
        return topic_id;
    }

    public void setTopic_id(Integer topic_id) {
        this.topic_id = topic_id;
    }

    public Integer getSubject_id() {
        return subject_id;
    }

    public void setSubject_id(Integer subject_id) {
        this.subject_id = subject_id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
