package org.example.repository;

import org.example.repository.modelo.PreguntaApoyoEstudiante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreguntaApoyoEstudianteRepository extends JpaRepository<PreguntaApoyoEstudiante, Integer> {

    List<PreguntaApoyoEstudiante> findByUsuarioIdOrderByFechaCreacionDesc(Integer usuarioId);

    void deleteByUsuarioId(Integer usuarioId);
}