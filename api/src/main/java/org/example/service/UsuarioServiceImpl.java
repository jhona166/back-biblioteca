package org.example.service;

import org.example.repository.IUsuarioRepository;
import org.example.repository.modelo.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    private final IUsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(IUsuarioRepository usuarioRepository,
                              PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void crear(User user) {
        if (user == null) {
            throw new IllegalArgumentException("El usuario es obligatorio.");
        }

        if (user.getCorreo() == null || user.getCorreo().trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }

        String correo = user.getCorreo().trim().toLowerCase();
        User existente = usuarioRepository.buscarPorCorreo(correo);
        if (existente != null) {
            throw new IllegalArgumentException("Ya existe un usuario con ese correo.");
        }

        user.setCorreo(correo);

        if (user.getContrasenia() == null || user.getContrasenia().isBlank()) {
            throw new IllegalArgumentException("La contraseña es obligatoria.");
        }

        if (!esHashBCrypt(user.getContrasenia())) {
            user.setContrasenia(passwordEncoder.encode(user.getContrasenia()));
        }

        usuarioRepository.insertar(user);
    }

    @Override
    public void actualizar(User user) {
        if (user == null) {
            throw new IllegalArgumentException("El usuario es obligatorio.");
        }

        if (user.getCorreo() != null) {
            user.setCorreo(user.getCorreo().trim().toLowerCase());
        }

        if (user.getContrasenia() != null && !user.getContrasenia().isBlank()) {
            if (!esHashBCrypt(user.getContrasenia())) {
                user.setContrasenia(passwordEncoder.encode(user.getContrasenia()));
            }
        }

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

    @Override
    public User buscarPorCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            return null;
        }
        return usuarioRepository.buscarPorCorreo(correo.trim().toLowerCase());
    }

    @Override
    public User login(String correo, String contrasenia) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }

        if (contrasenia == null || contrasenia.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña es obligatoria.");
        }

        User u = usuarioRepository.buscarPorCorreo(correo.trim().toLowerCase());
        if (u == null) {
            throw new IllegalArgumentException("Credenciales inválidas.");
        }

        String guardada = u.getContrasenia();
        if (guardada == null || guardada.isBlank()) {
            throw new IllegalArgumentException("Credenciales inválidas.");
        }

        boolean passwordOk;

        if (esHashBCrypt(guardada)) {
            passwordOk = passwordEncoder.matches(contrasenia, guardada);
        } else {
            passwordOk = guardada.equals(contrasenia);

            if (passwordOk) {
                u.setContrasenia(passwordEncoder.encode(contrasenia));
                usuarioRepository.actualizar(u);
            }
        }

        if (!passwordOk) {
            throw new IllegalArgumentException("Credenciales inválidas.");
        }

        validarCuentaParaLogin(u);

        return u;
    }

    private void validarCuentaParaLogin(User u) {
        String estado = norm(u.getEstado());
        String rol = norm(u.getRol());
        boolean emailVerificado = Boolean.TRUE.equals(u.getEmailVerificado());

        if ("RECHAZADO".equals(estado)) {
            throw new IllegalArgumentException("Tu solicitud fue rechazada.");
        }

        if ("PENDIENTE_VERIFICACION".equals(estado) || !emailVerificado) {
            throw new IllegalArgumentException("Debes verificar tu correo antes de iniciar sesión.");
        }

        if (("PROFESOR".equals(rol) || "DOCENTE".equals(rol))
                && "PENDIENTE_APROBACION".equals(estado)) {
            throw new IllegalArgumentException("Tu cuenta docente está pendiente de aprobación.");
        }

        if (!estado.isBlank() && !"ACTIVO".equals(estado)) {
            throw new IllegalArgumentException("Tu cuenta no está activa.");
        }
    }

    private boolean esHashBCrypt(String value) {
        if (value == null) return false;
        return value.startsWith("$2a$") || value.startsWith("$2b$") || value.startsWith("$2y$");
    }

    private String norm(String value) {
        return value == null ? "" : value.trim().toUpperCase();
    }
}