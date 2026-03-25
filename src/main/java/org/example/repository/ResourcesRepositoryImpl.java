package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.repository.modelo.Resource;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Repository
@Transactional
public class ResourcesRepositoryImpl implements IResourcesRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Resource> buscarRecursos(String q,
                                         Integer subjectId,
                                         Integer topicId,
                                         String nivel,
                                         String tipo) {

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

        TypedQuery<Resource> query = entityManager.createQuery(jpql, Resource.class);
        query.setParameter("q", q);
        query.setParameter("subjectId", subjectId);
        query.setParameter("topicId", topicId);
        query.setParameter("nivel", nivel);
        query.setParameter("tipo", tipo);

        return query.getResultList();
    }

    @Override
    public List<Resource> buscarRecursosPopulares(Integer subjectId,
                                                  String nivel) {

        String jpql = """
                SELECT r FROM Resource r
                WHERE
                    (:subjectId IS NULL OR r.subjectId = :subjectId)
                AND (:nivel IS NULL OR r.nivel = :nivel)
                ORDER BY r.createdAt DESC
                """;

        TypedQuery<Resource> query = entityManager.createQuery(jpql, Resource.class);
        query.setParameter("subjectId", subjectId);
        query.setParameter("nivel", nivel);

        return query.getResultList();
    }

    @Override
    public void insertar(Resource resource) {
        entityManager.persist(resource);
        entityManager.flush();
    }

    @Override
    public void actualizar(Resource resource) {
        entityManager.merge(resource);
        entityManager.flush();
    }

    @Override
    public void eliminar(Integer id) {
        Resource r = buscarPorId(id);
        if (r != null) {
            entityManager.remove(r);
            entityManager.flush();
        }
    }

    @Override
    public Resource buscarPorId(Integer id) {
        return entityManager.find(Resource.class, id);
    }

    @Override
    public List<Resource> buscarPorIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }

        TypedQuery<Resource> query = entityManager.createQuery(
                "SELECT r FROM Resource r WHERE r.id IN :ids",
                Resource.class
        );
        query.setParameter("ids", ids);
        return query.getResultList();
    }
}