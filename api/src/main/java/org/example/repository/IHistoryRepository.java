package org.example.repository;

import org.example.repository.modelo.History;
import java.util.List;

public interface IHistoryRepository {

    public void insertar(History history);

    public List<History> buscarPorUsuario(Integer usuarioId);

    public Long contarPorRecurso(Integer recursoId);

    public Long contarPorUsuarioYRecurso(Integer usuarioId, Integer recursoId);
}
