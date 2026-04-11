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

    @Override
    public List<Object[]> aggInternosUsuario(Integer usuarioId, int limit) {
        return em.createQuery(
                        "SELECT h.recursoId, AVG(COALESCE(h.relevancia, 1)), COUNT(h) " +
                                "FROM History h " +
                                "WHERE h.usuarioId = :u AND h.recursoId IS NOT NULL " +
                                "GROUP BY h.recursoId " +
                                "ORDER BY AVG(COALESCE(h.relevancia, 1)) DESC, COUNT(h) DESC",
                        Object[].class
                )
                .setParameter("u", usuarioId)
                .setMaxResults(Math.max(limit, 1))
                .getResultList();
    }

    @Override
    public List<Object[]> aggExternosUsuario(Integer usuarioId, int limit) {
        return em.createQuery(
                        "SELECT h.externalUrl, h.externalTitle, h.year, AVG(COALESCE(h.relevancia, 1)), COUNT(h) " +
                                "FROM History h " +
                                "WHERE h.usuarioId = :u AND h.recursoId IS NULL AND h.externalUrl IS NOT NULL " +
                                "GROUP BY h.externalUrl, h.externalTitle, h.year " +
                                "ORDER BY AVG(COALESCE(h.relevancia, 1)) DESC, COUNT(h) DESC",
                        Object[].class
                )
                .setParameter("u", usuarioId)
                .setMaxResults(Math.max(limit, 1))
                .getResultList();
    }

    @Override
    public List<Object[]> aggInternosGlobal(int limit) {
        return em.createQuery(
                        "SELECT h.recursoId, AVG(COALESCE(h.relevancia, 1)), COUNT(h) " +
                                "FROM History h " +
                                "WHERE h.recursoId IS NOT NULL " +
                                "GROUP BY h.recursoId " +
                                "ORDER BY COUNT(h) DESC, AVG(COALESCE(h.relevancia, 1)) DESC",
                        Object[].class
                )
                .setMaxResults(Math.max(limit, 1))
                .getResultList();
    }

    @Override
    public List<Object[]> aggExternosGlobal(int limit) {
        return em.createQuery(
                        "SELECT h.externalUrl, h.externalTitle, h.year, AVG(COALESCE(h.relevancia, 1)), COUNT(h) " +
                                "FROM History h " +
                                "WHERE h.recursoId IS NULL AND h.externalUrl IS NOT NULL " +
                                "GROUP BY h.externalUrl, h.externalTitle, h.year " +
                                "ORDER BY COUNT(h) DESC, AVG(COALESCE(h.relevancia, 1)) DESC",
                        Object[].class
                )
                .setMaxResults(Math.max(limit, 1))
                .getResultList();
    }

    @Override
    public Long contarPorUsuarioYUrl(Integer usuarioId, String url) {
        return em.createQuery(
                        "SELECT COUNT(h) FROM History h WHERE h.usuarioId = :u AND h.externalUrl = :url",
                        Long.class
                )
                .setParameter("u", usuarioId)
                .setParameter("url", url)
                .getSingleResult();
    }

    @Override
    public void deleteByUsuarioId(Integer usuarioId) {
        em.createQuery("DELETE FROM History h WHERE h.usuarioId = :u")
                .setParameter("u", usuarioId)
                .executeUpdate();
    }
}