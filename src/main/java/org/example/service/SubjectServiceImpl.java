package org.example.service;

import org.example.repository.ISubjectRepository;
import org.example.repository.modelo.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectServiceImpl implements ISubjectService {

    @Autowired
    private ISubjectRepository subjectRepository;

    @Override
    public void crear(Subject subject) {
        subjectRepository.insertar(subject);
    }

    @Override
    public void actualizar(Subject subject) {
        subjectRepository.actualizar(subject);
    }

    @Override
    public void eliminar(Integer id) {
        subjectRepository.eliminar(id);
    }

    @Override
    public Subject buscarPorId(Integer id) {
        return subjectRepository.buscarPorId(id);
    }

    @Override
    public List<Subject> buscarTodos() {
        return subjectRepository.buscarTodos();
    }

    @Override
    public List<Subject> buscarPorNombre(String nombre) {
        return subjectRepository.buscarPorNombre(nombre);
    }

    @Override
    public Subject buscarPorCodigo(String codigo) {
        return subjectRepository.buscarPorAsignatura(codigo);
    }
}
