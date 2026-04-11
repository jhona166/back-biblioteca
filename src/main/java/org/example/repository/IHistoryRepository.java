package org.example.repository;

import org.example.repository.modelo.History;
import java.util.List;

public interface IHistoryRepository {

    void insertar(History history);

    List<History> buscarPorUsuario(Integer usuarioId);

    Long contarPorRecurso(Integer recursoId);

    Long contarPorUsuarioYRecurso(Integer usuarioId, Integer recursoId);

    List<History> buscarPorUsuarioPaginado(Integer usuarioId, int offset, int limit);

    Long contarPorUsuario(Integer usuarioId);

    List<Object[]> aggInternosUsuario(Integer usuarioId, int limit);

    List<Object[]> aggExternosUsuario(Integer usuarioId, int limit);

    List<Object[]> aggInternosGlobal(int limit);

    List<Object[]> aggExternosGlobal(int limit);

    Long contarPorUsuarioYUrl(Integer usuarioId, String url);

    void deleteByUsuarioId(Integer usuarioId);
}