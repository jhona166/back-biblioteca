package org.example.service;

import org.example.dto.AreaEspecificaDto;
import org.example.dto.AreaEstudioDto;

import java.util.List;

public interface IAreaService {
    List<AreaEstudioDto> listarAreas();
    AreaEstudioDto crearArea(String nombre);
    void eliminarArea(Integer areaId);

    List<AreaEspecificaDto> listarEspecificas(Integer areaId);
    AreaEspecificaDto crearEspecifica(Integer areaId, String nombre);
    void eliminarEspecifica(Integer espId);
}