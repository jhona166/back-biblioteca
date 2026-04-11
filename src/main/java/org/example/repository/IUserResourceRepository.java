package org.example.repository;

import org.example.repository.modelo.UserResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface IUserResourceRepository {

    void insertar(UserResource userResource);
    void actualizar(UserResource userResource);
    void eliminar(Integer id);
    UserResource buscarPorId(Integer id);

    List<UserResource> findByUsuarioId(Integer usuarioId);

    Page<UserResource> findByUsuarioId(Integer usuarioId, Pageable pageable);

    long countByUsuarioId(Integer usuarioId);

    List<UserResource> findByUsuarioIdAndTipo(Integer usuarioId, String tipo);

    Page<UserResource> findByUsuarioIdAndTipo(Integer usuarioId, String tipo, Pageable pageable);

    long countByUsuarioIdAndTipo(Integer usuarioId, String tipo);

    List<UserResource> findByUsuarioIdAndTipoAndSemestreId(Integer usuarioId, String tipo, String semestreId);

    List<UserResource> findByUsuarioIdAndTipoAndSemestreIdAndMateriaId(
            Integer usuarioId, String tipo, String semestreId, Integer materiaId
    );

    Page<UserResource> findByUsuarioIdAndTipoAndSemestreId(
            Integer usuarioId, String tipo, String semestreId, Pageable pageable
    );

    Optional<UserResource> findByUsuarioIdAndRecursoIdAndSemestreIdAndMateriaIdAndTipo(
            Integer usuarioId, Integer recursoId, String semestreId, Integer materiaId, String tipo
    );

    boolean existsByUsuarioIdAndRecursoIdAndSemestreIdAndMateriaIdAndTipo(
            Integer usuarioId, Integer recursoId, String semestreId, Integer materiaId, String tipo
    );

    void deleteByUsuarioIdAndRecursoIdAndSemestreIdAndMateriaIdAndTipo(
            Integer usuarioId, Integer recursoId, String semestreId, Integer materiaId, String tipo
    );

    void deleteByUsuarioIdAndTipo(Integer usuarioId, String tipo);

    void deleteByUsuarioId(Integer usuarioId);
}