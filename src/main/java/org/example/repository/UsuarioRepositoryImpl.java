package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.example.repository.modelo.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class UsuarioRepositoryImpl implements IUsuarioRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public User buscarPorId(Integer id) {
        return entityManager.find(User.class, id);
    }

    @Override
    public void insertar(User user) {
        entityManager.persist(user);
    }

    @Override
    public void actualizar(User user) {
        entityManager.merge(user);
    }

    @Override
    public void eliminar(Integer id) {
        User u = buscarPorId(id);
        if (u != null) {
            entityManager.remove(u);
        }
    }

    @Override
    public List<User> buscarTodos() {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u ORDER BY u.id ASC",
                User.class
        );
        return query.getResultList();
    }

    @Override
    public List<User> buscarPorNombre(String nombre) {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u " +
                        "WHERE LOWER(u.nombre) LIKE LOWER(:dato) " +
                        "ORDER BY u.nombre ASC",
                User.class
        );
        query.setParameter("dato", "%" + nombre + "%");
        return query.getResultList();
    }

    @Override
    public List<User> buscarPorRol(String rol) {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u " +
                        "WHERE UPPER(u.rol) = UPPER(:rol) " +
                        "ORDER BY u.nombre ASC",
                User.class
        );
        query.setParameter("rol", rol);
        return query.getResultList();
    }

    @Override
    public User buscarPorCorreo(String correo) {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u WHERE LOWER(u.correo) = LOWER(:correo)",
                User.class
        );
        query.setParameter("correo", correo);

        List<User> res = query.getResultList();
        return res.isEmpty() ? null : res.get(0);
    }

    @Override
    public User buscarPorCorreoYContrasenia(String correo, String contrasenia) {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u " +
                        "WHERE LOWER(u.correo) = LOWER(:correo) " +
                        "AND u.contrasenia = :contrasenia",
                User.class
        );
        query.setParameter("correo", correo);
        query.setParameter("contrasenia", contrasenia);

        List<User> res = query.getResultList();
        return res.isEmpty() ? null : res.get(0);
    }

    @Override
    public boolean existePorCorreo(String correo) {
        TypedQuery<Long> query = entityManager.createQuery(
                "SELECT COUNT(u) FROM User u WHERE LOWER(u.correo) = LOWER(:correo)",
                Long.class
        );
        query.setParameter("correo", correo);

        Long total = query.getSingleResult();
        return total != null && total > 0;
    }

    @Override
    public User buscarPorToken(String token) {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u WHERE u.verificationToken = :token",
                User.class
        );
        query.setParameter("token", token);

        List<User> res = query.getResultList();
        return res.isEmpty() ? null : res.get(0);
    }

    @Override
    public User buscarPorResetToken(String token) {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u WHERE u.resetToken = :token",
                User.class
        );
        query.setParameter("token", token);

        List<User> res = query.getResultList();
        return res.isEmpty() ? null : res.get(0);
    }

    @Override
    public List<User> buscarPorEstadoYRol(String estado, String rol) {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u " +
                        "WHERE UPPER(u.estado) = UPPER(:estado) " +
                        "AND UPPER(u.rol) = UPPER(:rol) " +
                        "ORDER BY u.id ASC",
                User.class
        );
        query.setParameter("estado", estado);
        query.setParameter("rol", rol);

        return query.getResultList();
    }

    @Override
    public List<User> buscarPendientesProfesores() {
        TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u " +
                        "WHERE UPPER(u.estado) = 'PENDIENTE_APROBACION' " +
                        "AND (UPPER(u.rol) = 'PROFESOR' OR UPPER(u.rol) = 'DOCENTE') " +
                        "ORDER BY u.id ASC",
                User.class
        );
        return query.getResultList();
    }
}