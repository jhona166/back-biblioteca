package org.example.repository;
import org.example.repository.modelo.UserResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface IUserResourceRepository {

    // CRUD básicos (manual)
    void insertar(UserResource userResource);
    void actualizar(UserResource userResource);
    void eliminar(Integer id);
    UserResource buscarPorId(Integer id);

    // =========================
    // BÁSICOS POR USUARIO
    // =========================
    List<UserResource> findByUsuarioId(Integer usuarioId);

    Page<UserResource> findByUsuarioId(Integer usuarioId, Pageable pageable);

    long countByUsuarioId(Integer usuarioId);

    // =========================
    // FILTROS: RUTA / FAVORITO / HISTORIAL
    // =========================
    List<UserResource> findByUsuarioIdAndTipo(Integer usuarioId, String tipo);

    Page<UserResource> findByUsuarioIdAndTipo(Integer usuarioId, String tipo, Pageable pageable);

    long countByUsuarioIdAndTipo(Integer usuarioId, String tipo);

    // =========================
    // FILTRO POR SEMESTRE / MATERIA
    // =========================
    List<UserResource> findByUsuarioIdAndTipoAndSemestreId(Integer usuarioId, String tipo, String semestreId);

    List<UserResource> findByUsuarioIdAndTipoAndSemestreIdAndMateriaId(
            Integer usuarioId, String tipo, String semestreId, Integer materiaId
    );

    Page<UserResource> findByUsuarioIdAndTipoAndSemestreId(
            Integer usuarioId, String tipo, String semestreId, Pageable pageable
    );

    // =========================
    // VALIDAR / EVITAR DUPLICADO
    // =========================
    Optional<UserResource> findByUsuarioIdAndRecursoIdAndSemestreIdAndMateriaIdAndTipo(
            Integer usuarioId, Integer recursoId, String semestreId, Integer materiaId, String tipo
    );

    boolean existsByUsuarioIdAndRecursoIdAndSemestreIdAndMateriaIdAndTipo(
            Integer usuarioId, Integer recursoId, String semestreId, Integer materiaId, String tipo
    );

    // =========================
    // BORRAR
    // =========================
    void deleteByUsuarioIdAndRecursoIdAndSemestreIdAndMateriaIdAndTipo(
            Integer usuarioId, Integer recursoId, String semestreId, Integer materiaId, String tipo
    );

    void deleteByUsuarioIdAndTipo(Integer usuarioId, String tipo);

}
