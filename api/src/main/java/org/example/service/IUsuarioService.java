package org.example.service;

import org.example.repository.modelo.User;

import java.util.List;

public interface IUsuarioService {

    void crear(User user);

    void actualizar(User user);

    void eliminar(Integer id);

    User buscarPorId(Integer id);

    List<User> buscarTodos();

    List<User> buscarPorNombre(String nombre);

    List<User> buscarPorRol(String rol);

    User buscarPorCorreo(String correo);

    User login(String correo, String contrasenia);
}