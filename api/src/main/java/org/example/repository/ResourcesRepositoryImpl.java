package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.repository.modelo.Resource;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ResourcesRepositoryImpl implements IResourcesRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void insertar(Resource resource) {
        this.entityManager.persist(resource);
    }

    @Override
    public void actualizar(Resource resource) {
        this.entityManager.merge(resource);
    }

    @Override
    public void eliminar(Integer id) {
        Resource r = this.buscarPorId(id);
        if (r != null) this.entityManager.remove(r);
    }

    @Override
    public Resource buscarPorId(Integer id) {
        return this.entityManager.find(Resource.class, id);
    }

    @Override
    public List<Resource> buscarRecursos(String q, Integer subjectId, Integer topicId, String nivel, String tipo) {

        String jpql = """
            SELECT r FROM Resource r
            WHERE
                (:q IS NULL OR LOWER(r.titulo) LIKE LOWER(CONCAT('%', :q, '%'))
                 OR LOWER(r.resumen) LIKE LOWER(CONCAT('%', :q, '%')))
            AND (:subjectId IS NULL OR r.subjectId = :subjectId)
            AND (:topicId IS NULL OR r.topicId = :topicId)
            AND (:nivel IS NULL OR r.nivel = :nivel)
            AND (:tipo IS NULL OR r.tipo = :tipo)
            ORDER BY r.createdAt DESC
        """;

        TypedQuery<Resource> query = this.entityManager.createQuery(jpql, Resource.class);
        query.setParameter("q", (q == null || q.trim().isEmpty()) ? null : q.trim().toLowerCase());
        query.setParameter("subjectId", subjectId);
        query.setParameter("topicId", topicId);
        query.setParameter("nivel", (nivel == null || nivel.trim().isEmpty()) ? null : nivel.trim());
        query.setParameter("tipo", (tipo == null || tipo.trim().isEmpty()) ? null : tipo.trim());

        return query.getResultList();
    }

    @Override
    public List<Resource> buscarRecursosPopulares(Integer subjectId, String nivel) {
        String jpql = """
            SELECT r FROM Resource r
            WHERE (:subjectId IS NULL OR r.subjectId = :subjectId)
              AND (:nivel IS NULL OR r.nivel = :nivel)
            ORDER BY r.createdAt DESC
        """;

        TypedQuery<Resource> query = this.entityManager.createQuery(jpql, Resource.class);
        query.setParameter("subjectId", subjectId);
        query.setParameter("nivel", (nivel == null || nivel.trim().isEmpty()) ? null : nivel.trim());
        query.setMaxResults(20);

        return query.getResultList();
    }
}