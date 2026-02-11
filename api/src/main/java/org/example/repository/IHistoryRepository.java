package org.example.repository;
import org.example.repository.modelo.History;

import java.util.List;

public interface IHistoryRepository {

    void insertar(History history);

    List<History> buscarPorUsuario(Integer usuarioId);

    List<History> buscarPorUsuarioPaginado(Integer usuarioId, int offset, int limit);

    Long contarPorUsuario(Integer usuarioId);

    Long contarPorRecurso(Integer recursoId);

    Long contarPorUsuarioYRecurso(Integer usuarioId, Integer recursoId);
}
