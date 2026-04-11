package org.example.repository;

import org.example.dto.TraceDataDto;
import org.example.dto.TraceResumenDto;

import java.util.List;

public interface ITraceRepository {
    void upsertLogin(Integer usuId);
    void updateLastSeen(Integer usuId);

    TraceDataDto buscarPorUsuarioId(Integer usuId);

    List<TraceResumenDto> listarResumenPorRol(String rol);

    void deleteByUsuarioId(Integer usuId);
}