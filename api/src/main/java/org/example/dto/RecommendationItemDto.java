package org.example.dto;

public class RecommendationItemDto {

    private String fuente; // "INTERNO" | "OPENALEX"
    private String titulo;
    private Integer anio;
    private String tipo;
    private String nivel;
    private String url;

    // score del bandit (promedio relevancia)
    private Double score;
    private Long clicks;

    public RecommendationItemDto() {}

    public String getFuente() { return fuente; }
    public void setFuente(String fuente) { this.fuente = fuente; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }

    public Long getClicks() { return clicks; }
    public void setClicks(Long clicks) { this.clicks = clicks; }
}
