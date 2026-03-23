package org.example.security;

public record AuthUser(
        Integer id,
        String rol,
        String correo,
        String nombre,
        String apellido
) {
    public String rolNorm() {
        return (rol == null) ? "" : rol.trim().toUpperCase();
    }

    public boolean esProfesorOAdmin() {
        String r = rolNorm();
        return r.equals("ADMIN") || r.equals("PROFESOR") || r.equals("DOCENTE");
    }

    public boolean esEstudiante() {
        String r = rolNorm();
        return r.equals("ESTUDIANTE") || r.equals("USUARIO");
    }
}