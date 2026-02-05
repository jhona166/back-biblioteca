package org.example.service;

import org.example.repository.IUsuarioRepository;
import org.example.repository.modelo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Override
    public void crear(User user) {
        // ✅ Validar si el correo ya existe (evita duplicados)
        User existente = usuarioRepository.buscarPorCorreo(user.getCorreo());
        if (existente != null) {
            throw new IllegalArgumentException("Ya existe un usuario con ese correo.");
        }

        // aquí podrías encriptar la contraseña antes de guardar
        usuarioRepository.insertar(user);
    }

    @Override
    public void actualizar(User user) {
        usuarioRepository.actualizar(user);
    }

    @Override
    public void eliminar(Integer id) {
        usuarioRepository.eliminar(id);
    }

    @Override
    public User buscarPorId(Integer id) {
        return usuarioRepository.buscarPorId(id);
    }

    @Override
    public List<User> buscarTodos() {
        return usuarioRepository.buscarTodos();
    }

    @Override
    public List<User> buscarPorNombre(String nombre) {
        return usuarioRepository.buscarPorNombre(nombre);
    }

    @Override
    public List<User> buscarPorRol(String rol) {
        return usuarioRepository.buscarPorRol(rol);
    }

    // ✅ NUEVO
    @Override
    public User buscarPorCorreo(String correo) {
        return usuarioRepository.buscarPorCorreo(correo);
    }

    // ✅ NUEVO: Login real
    @Override
    public User login(String correo, String contrasenia) {
        User u = usuarioRepository.buscarPorCorreo(correo);
        if (u == null) return null;

        //Ojo Encriptacion
        // ⚠️ por ahora comparas texto plano (luego lo encriptamos)
        if (u.getContrasenia() != null && u.getContrasenia().equals(contrasenia)) {
            return u;
        }
        return null;
    }
}
