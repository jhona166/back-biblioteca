package org.example.dto;

public class GenerarPreguntasRequest {
    private String tema;
    private String nivel;     // basico|intermedio|avanzado
    private Integer cantidad; // 1..20
    private String tipo;      // desarrollo|abierta|analisis

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}