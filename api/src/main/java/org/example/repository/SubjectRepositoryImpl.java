package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.repository.modelo.Subject;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SubjectRepositoryImpl implements ISubjectRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Subject> buscarTodos() {
        return entityManager
                .createQuery("SELECT s FROM Subject s ORDER BY s.id", Subject.class)
                .getResultList();
    }

    @Override
    public Subject buscarPorId(Integer id) {
        return entityManager
                .createQuery("SELECT s FROM Subject s WHERE s.id = :id", Subject.class)
                .setParameter("id", id)
                .getSingleResult();
    }

    @Override
    public Subject buscarPorAsignatura(String codigo) {
        return entityManager
                .createQuery("SELECT s FROM Subject s WHERE s.codigo = :codigo", Subject.class)
                .setParameter("codigo", codigo)
                .getSingleResult();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<String> buscarTemarioPorAsigId(Integer asigId) {
        return entityManager.createNativeQuery("""
                        SELECT descripcion
                        FROM asignatura_descripcion
                        WHERE asig_id = :id
                        ORDER BY descripcion
                        """)
                .setParameter("id", asigId)
                .getResultList();
    }
}