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

    // ====== NUEVO: agregados para recomendaciones ======

    // internos por usuario: [recursoId, avg(relevancia), count]
    List<Object[]> aggInternosUsuario(Integer usuarioId, int limit);

    // externos por usuario: [externalUrl, externalTitle, year, avg(relevancia), count]
    List<Object[]> aggExternosUsuario(Integer usuarioId, int limit);

    // populares globales internos: [recursoId, avg(relevancia), count]
    List<Object[]> aggInternosGlobal(int limit);

    // populares globales externos: [externalUrl, externalTitle, year, avg(relevancia), count]
    List<Object[]> aggExternosGlobal(int limit);

    //mejoras de las recompensas
    //Interes del usuario mediante entradas, descargas, etc
    public Long contarPorUsuarioYUrl(Integer usuarioId, String url);

}
