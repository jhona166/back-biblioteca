package org.example.service;

import org.example.repository.modelo.User;

import java.util.List;

public interface IUsuarioService {

    public void crear(User user);

    public void actualizar(User user);

    public void eliminar(Integer id);

    public User buscarPorId(Integer id);

    public List<User> buscarTodos();

    public List<User> buscarPorNombre(String nombre);

    public List<User> buscarPorRol(String rol);

    // Validar por correo (registro / login)
    User buscarPorCorreo(String correo);

    // Login real (correo + contraseña)
    User login(String correo, String contrasenia);

}
