package org.example.dto;

public class UserResourceRequest {
    private Integer usuarioId;
    private Integer recursoId;     // si es recurso interno
    private String semestreId;     // "PRIMERO", "SEGUNDO"... o "SEMESTRE 1" como tú uses
    private Integer materiaId;     // id de materia
    private String tipo;           // "RUTA" | "FAVORITO" | "HISTORIAL"

    // getters/setters
    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }

    public Integer getRecursoId() { return recursoId; }
    public void setRecursoId(Integer recursoId) { this.recursoId = recursoId; }

    public String getSemestreId() { return semestreId; }
    public void setSemestreId(String semestreId) { this.semestreId = semestreId; }

    public Integer getMateriaId() { return materiaId; }
    public void setMateriaId(Integer materiaId) { this.materiaId = materiaId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
