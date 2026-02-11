package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.example.repository.modelo.History;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class HistoryRepositoryImpl implements IHistoryRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void insertar(History history) {
        em.persist(history);
    }

    @Override
    public List<History> buscarPorUsuario(Integer usuarioId) {
        return em.createQuery(
                        "SELECT h FROM History h WHERE h.usuarioId = :u ORDER BY h.clickedAt DESC",
                        History.class
                )
                .setParameter("u", usuarioId)
                .getResultList();
    }

    @Override
    public List<History> buscarPorUsuarioPaginado(Integer usuarioId, int offset, int limit) {
        return em.createQuery(
                        "SELECT h FROM History h WHERE h.usuarioId = :u ORDER BY h.clickedAt DESC",
                        History.class
                )
                .setParameter("u", usuarioId)
                .setFirstResult(Math.max(offset, 0))
                .setMaxResults(Math.max(limit, 1))
                .getResultList();
    }

    @Override
    public Long contarPorUsuario(Integer usuarioId) {
        return em.createQuery(
                        "SELECT COUNT(h) FROM History h WHERE h.usuarioId = :u",
                        Long.class
                )
                .setParameter("u", usuarioId)
                .getSingleResult();
    }

    @Override
    public Long contarPorRecurso(Integer recursoId) {
        return em.createQuery(
                        "SELECT COUNT(h) FROM History h WHERE h.recursoId = :r",
                        Long.class
                )
                .setParameter("r", recursoId)
                .getSingleResult();
    }

    @Override
    public Long contarPorUsuarioYRecurso(Integer usuarioId, Integer recursoId) {
        return em.createQuery(
                        "SELECT COUNT(h) FROM History h WHERE h.usuarioId = :u AND h.recursoId = :r",
                        Long.class
                )
                .setParameter("u", usuarioId)
                .setParameter("r", recursoId)
                .getSingleResult();
    }
}
