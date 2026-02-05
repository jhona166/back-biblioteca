package org.example.repository;

import org.example.repository.modelo.User;
import java.util.List;

public interface IUsuarioRepository {

    User buscarPorId(Integer id);
    void insertar(User user);
    void actualizar(User user);
    void eliminar(Integer id);

    List<User> buscarTodos();
    List<User> buscarPorNombre(String nombre);
    List<User> buscarPorRol(String rol);

    // Login
    User buscarPorCorreo(String correo);
    User buscarPorCorreoYContrasenia(String correo, String contrasenia);
}


