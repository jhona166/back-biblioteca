package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.repository.modelo.History;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class HistoryRepositoryImpl implements IHistoryRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void insertar(History history) {
        entityManager.persist(history);
    }

    @Override
    public List<History> buscarPorUsuario(Integer usuarioId) {
        String jpql = "SELECT h FROM History h WHERE h.usuarioId = :usuarioId ORDER BY h.clickedAt DESC";
        TypedQuery<History> query = entityManager.createQuery(jpql, History.class);
        query.setParameter("usuarioId", usuarioId);
        return query.getResultList();
    }

    @Override
    public Long contarPorRecurso(Integer recursoId) {
        String jpql = "SELECT COUNT(h) FROM History h WHERE h.recursoId = :recursoId";
        TypedQuery<Long> query = entityManager.createQuery(jpql, Long.class);
        query.setParameter("recursoId", recursoId);
        return query.getSingleResult();
    }

    @Override
    public Long contarPorUsuarioYRecurso(Integer usuarioId, Integer recursoId) {
        String jpql = "SELECT COUNT(h) FROM History h WHERE h.usuarioId = :usuarioId AND h.recursoId = :recursoId";
        TypedQuery<Long> query = entityManager.createQuery(jpql, Long.class);
        query.setParameter("usuarioId", usuarioId);
        query.setParameter("recursoId", recursoId);
        return query.getSingleResult();
    }
}
