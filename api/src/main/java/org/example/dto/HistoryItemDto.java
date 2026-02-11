package org.example.dto;

import java.time.LocalDateTime;

public class HistoryItemDto {

    private LocalDateTime fecha;
    private String fuente;   // INTERNO | OPENALEX

    private String titulo;
    private String tipo;
    private String nivel;
    private Integer anio;
    private String url;

    public HistoryItemDto() {}

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getFuente() { return fuente; }
    public void setFuente(String fuente) { this.fuente = fuente; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
}
