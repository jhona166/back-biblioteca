package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.repository.modelo.Topic;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class TopicRepositoryImpl implements ITopicRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Topic> buscarPorSubject_Id(Integer subjectId) {
        TypedQuery<Topic> query = entityManager.createQuery(
                "SELECT t FROM Topic t WHERE t.subject.id = :subjectId",
                Topic.class
        );
        query.setParameter("subjectId", subjectId);
        return query.getResultList();
    }

    @Override
    public List<Topic> buscarPorNombre(String nombre) {
        TypedQuery<Topic> query = entityManager.createQuery(
                "SELECT t FROM Topic t WHERE LOWER(t.nombre) LIKE LOWER(:dato)",
                Topic.class
        );
        query.setParameter("dato", "%" + nombre + "%");
        return query.getResultList();
    }
}
