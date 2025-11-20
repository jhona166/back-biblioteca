package org.example.repository;

import org.example.repository.modelo.User;

import java.util.List;

public interface IUsuarioRepository {
    public User buscarPorId(Integer id);
    public void insertar(User user);
    public void actualizar(User user);
    public void eliminar(Integer id);

    public List<User> buscarTodos();

    public List<User> buscarPorNombre(String nombre);
     public List<User> buscarPorRol(String rol);


}
