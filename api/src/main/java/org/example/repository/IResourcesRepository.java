// Ojo pieza fundamental para el sistema de búsqueda

package org.example.repository;

import org.example.repository.modelo.Resource;
import java.util.List;

public interface IResourcesRepository {

    public void insertar(Resource resource);
    public void actualizar(Resource resource);
    public void eliminar(Integer id);
    Resource buscarPorId(Integer id);



    List<Resource> buscarRecursos(String q,
                                  Integer subjectId,
                                  Integer topicId,
                                  String nivel,
                                  String tipo);

    List<Resource> buscarRecursosPopulares(Integer subjectId,
                                           String nivel);
}
