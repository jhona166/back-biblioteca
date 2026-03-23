package org.example.service;

import org.example.dto.GuardarPreguntaRequest;
import org.example.dto.PreguntaBancoDto;

import java.util.List;

public interface IPreguntaBancoService {

    PreguntaBancoDto crear(Integer profesorId, GuardarPreguntaRequest req);

    PreguntaBancoDto actualizar(Integer profesorId, boolean esAdmin, Long id, GuardarPreguntaRequest req);

    void eliminar(Integer profesorId, boolean esAdmin, Long id);

    List<PreguntaBancoDto> listar(Integer profesorId, boolean esAdmin,
                                  String tema, String nivel, String tipo, Integer areaId, Integer espId);

    List<PreguntaBancoDto> listarParaEstudiante(String q, Integer areaId, Integer espId);
}