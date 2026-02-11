package org.example.dto;

public class ClickRequest {

    private Integer usuarioId;

    // INTERNO
    private Integer recursoId;

    // "INTERNO" | "OPENALEX"
    private String fuente;

    // OPENALEX
    private String titulo;
    private String url;
    private Integer year;

    // opcionales
    private String query;
    private Integer relevancia;

    public ClickRequest() {}

    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }

    public Integer getRecursoId() { return recursoId; }
    public void setRecursoId(Integer recursoId) { this.recursoId = recursoId; }

    public String getFuente() { return fuente; }
    public void setFuente(String fuente) { this.fuente = fuente; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }

    public Integer getRelevancia() { return relevancia; }
    public void setRelevancia(Integer relevancia) { this.relevancia = relevancia; }
}
