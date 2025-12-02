package org.example.service;

public interface IHistoryService {
    public void registrarClick(Integer usuarioId,
                        Integer recursoId,
                        String query,
                        Integer relevancia); // 1–5, puede ser null
}
