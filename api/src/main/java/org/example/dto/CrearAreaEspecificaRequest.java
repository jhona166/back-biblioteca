package org.example.dto;

public class CrearAreaEspecificaRequest {
    private Integer areaId;
    private String nombre;

    public Integer getAreaId() { return areaId; }
    public void setAreaId(Integer areaId) { this.areaId = areaId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}