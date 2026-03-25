package org.example.service;

import org.example.repository.ISubjectRepository;
import org.example.repository.modelo.Subject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SubjectServiceImpl implements ISubjectService {

    private final ISubjectRepository subjectRepository;

    public SubjectServiceImpl(ISubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Override
    public void crear(Subject subject) {
        validarSubject(subject, false);

        Subject existente = subjectRepository.buscarPorAsignatura(subject.getCodigo().trim());
        if (existente != null) {
            throw new IllegalArgumentException("Ya existe una materia con ese código.");
        }

        normalizarSubject(subject);

        if (subject.getId() == null) {
            subject.setId(subjectRepository.obtenerSiguienteIdManual());
        }

        subjectRepository.insertar(subject);
    }

    @Override
    public void actualizar(Subject subject) {
        if (subject.getId() == null) {
            throw new IllegalArgumentException("El id de la materia es obligatorio.");
        }

        validarSubject(subject, true);

        Subject existente = subjectRepository.buscarPorAsignatura(subject.getCodigo().trim());
        if (existente != null && !existente.getId().equals(subject.getId())) {
            throw new IllegalArgumentException("Ya existe otra materia con ese código.");
        }

        normalizarSubject(subject);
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

    private void validarSubject(Subject subject, boolean actualizando) {
        if (subject == null) {
            throw new IllegalArgumentException("La materia es obligatoria.");
        }

        if (subject.getNombre() == null || subject.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        if (subject.getCodigo() == null || subject.getCodigo().trim().isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }

        if (subject.getNivel() == null || subject.getNivel().trim().isEmpty()) {
            throw new IllegalArgumentException("El semestre es obligatorio.");
        }
    }

    private void normalizarSubject(Subject subject) {
        subject.setNombre(subject.getNombre().trim());
        subject.setCodigo(subject.getCodigo().trim().toUpperCase());
        subject.setNivel(subject.getNivel().trim().toUpperCase());

        if (subject.getDescripcion() != null) {
            subject.setDescripcion(subject.getDescripcion().trim());
        }

        if (subject.getTemasEspeciales() != null) {
            subject.setTemasEspeciales(subject.getTemasEspeciales().trim());
        }
    }
}