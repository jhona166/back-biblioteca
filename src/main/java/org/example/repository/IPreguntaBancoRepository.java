package org.example.repository;

import org.example.repository.modelo.PreguntaBanco;
import java.util.List;

public interface IPreguntaBancoRepository {

    PreguntaBanco buscarPorId(Long id);

    Long insertar(PreguntaBanco p);

    void actualizar(PreguntaBanco p);

    void eliminar(Long id);

    List<PreguntaBanco> listarFiltrado(
            Integer creadoPor,
            boolean esAdmin,
            String temaLike,
            String nivel,
            String tipo,
            Integer areaId,
            Integer espId
    );

    List<PreguntaBanco> listarPublico(String q, Integer areaId, Integer espId);
}