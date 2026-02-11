package org.example.service;

import org.example.dto.ClickRequest;
import org.example.dto.HistoryPageDto;

public interface IHistoryService {

    void registrarClick(ClickRequest request);
    HistoryPageDto listarPorUsuario(Integer usuarioId, Integer page, Integer size);
}
