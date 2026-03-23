package org.example.service;

import org.example.dto.TraceResumenDto;

import java.util.List;

public interface ITraceService {

    void registrarLogin(Integer usuId);
    void registrarActividad(Integer usuId);

    // profesor/admin: resumen de estudiantes (estado depende de onlineMinutes)
    List<TraceResumenDto> resumenEstudiantes(int onlineMinutes);
}