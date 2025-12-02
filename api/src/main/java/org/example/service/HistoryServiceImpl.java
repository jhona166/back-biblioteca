package org.example.service;

import org.example.repository.IHistoryRepository;
import org.example.repository.modelo.History;
import org.springframework.stereotype.Service;

@Service
public class HistoryServiceImpl implements IHistoryService {

    private final IHistoryRepository historyRepository;

    public HistoryServiceImpl(IHistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    @Override
    public void registrarClick(Integer usuarioId,
                               Integer recursoId,
                               String query,
                               Integer relevancia) {

        History h = new History();
        h.setUsuarioId(usuarioId);
        h.setRecursoId(recursoId);
        h.setQuery(query);
        h.setRelevancia(relevancia);

        historyRepository.insertar(h);
    }
}
