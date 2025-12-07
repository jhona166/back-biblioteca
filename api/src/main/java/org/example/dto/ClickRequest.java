package org.example.dto;

public class ClickRequest {
    private Integer usuarioId;
    private Integer recursoId;
    private String query;
    private Integer relevancia;// 1,2,3 según la importancia del click

    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }

    public Integer getRecursoId() { return recursoId; }
    public void setRecursoId(Integer recursoId) { this.recursoId = recursoId; }

    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }

    public Integer getRelevancia() { return relevancia; }
    public void setRelevancia(Integer relevancia) { this.relevancia = relevancia; }
}