package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.repository.modelo.Subject;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class SubjectRepositoryImpl implements ISubjectRepository {

    @PersistenceContext
    private EntityManager entityManager;


    // =====================
    // CRUD
    // =====================

    @Override
    public void insertar(Subject subject) {
        entityManager.persist(subject);
    }

    @Override
    public void actualizar(Subject subject) {
        entityManager.merge(subject);
    }

    @Override
    public void eliminar(Integer id) {
        Subject s = this.buscarPorId(id);
        if (s != null) {
            entityManager.remove(s);
        }
    }

    @Override
    public Subject buscarPorId(Integer id) {
        return entityManager.find(Subject.class, id);
    }

    @Override
    public List<Subject> buscarTodos() {
        TypedQuery<Subject> query = entityManager.createQuery(
                "SELECT s FROM Subject s ORDER BY s.nombre",
                Subject.class
        );
        return query.getResultList();
    }

    
    @Override
    public List<Subject> buscarPorNombre(String nombre) {
        TypedQuery<Subject> query = entityManager.createQuery(
                "SELECT s FROM Subject s WHERE LOWER(s.nombre) LIKE LOWER(:dato)",
                Subject.class
        );
        query.setParameter("dato", "%" + nombre + "%");
        return query.getResultList();
    }

    @Override
    public Subject buscarPorAsignatura(String codigo) {
        TypedQuery<Subject> query = entityManager.createQuery(
                "SELECT s FROM Subject s WHERE s.codigo = :codigo",
                Subject.class
        );
        query.setParameter("codigo", codigo);

        List<Subject> resultados = query.getResultList();
        return resultados.isEmpty() ? null : resultados.get(0);
    }
}