package org.example.service;

import org.example.repository.ISubjectRepository;
import org.example.repository.modelo.Subject;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectServiceImpl implements ISubjectService {

    private final ISubjectRepository repository;

    public SubjectServiceImpl(ISubjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Subject> buscarTodos() {
        return repository.buscarTodos();
    }

    @Override
    public Subject buscarPorId(Integer id) {
        return repository.buscarPorId(id);
    }

    @Override
    public Subject buscarPorAsignatura(String codigo) {
        return repository.buscarPorAsignatura(codigo);
    }

    @Override
    public List<Subject> buscarTodosTemas() {
        List<Subject> lista = repository.buscarTodos();
        for (Subject s : lista) {
            s.setTemario(repository.buscarTemarioPorAsigId(s.getId()));
        }
        return lista;
    }

    @Override
    public Subject buscarPorIdTemas(Integer id) {
        Subject s = repository.buscarPorId(id);
        s.setTemario(repository.buscarTemarioPorAsigId(id));
        return s;
    }
}