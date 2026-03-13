package org.example.service;

import org.example.dto.RegistroRequest;
import org.example.repository.IUsuarioRepository;
import org.example.repository.modelo.User;
import org.example.util.PasswordStrengthValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class RegistroService {

    private final IUsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public RegistroService(
            IUsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            EmailService emailService
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    public void registrar(RegistroRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("La solicitud de registro es obligatoria.");
        }

        if (req.getCorreo() == null || req.getCorreo().trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }

        if (usuarioRepository.existePorCorreo(req.getCorreo().trim().toLowerCase())) {
            throw new IllegalArgumentException("El correo ya está registrado.");
        }

        if (req.getNombre() == null || req.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        if (req.getApellido() == null || req.getApellido().trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido es obligatorio.");
        }

        if (req.getRol() == null || req.getRol().trim().isEmpty()) {
            throw new IllegalArgumentException("El rol es obligatorio.");
        }

        PasswordStrengthValidator.validar(req.getPassword());

        String token = UUID.randomUUID().toString();

        User u = new User();
        u.setNombre(req.getNombre().trim());
        u.setApellido(req.getApellido().trim());
        u.setCorreo(req.getCorreo().trim().toLowerCase());
        u.setContrasenia(passwordEncoder.encode(req.getPassword()));
        u.setRol(req.getRol().trim().toUpperCase());

        if (req.getSemestre() != null && !req.getSemestre().trim().isEmpty()) {
            u.setSemestre(req.getSemestre().trim().toUpperCase());
        } else {
            u.setSemestre(null);
        }

        u.setEmailVerificado(false);
        u.setEstado("PENDIENTE_VERIFICACION");
        u.setVerificationToken(token);
        u.setVerificationExpira(LocalDateTime.now().plusHours(24));
        u.setAprobadoPor(null);
        u.setAprobadoAt(null);
        u.setRechazoMotivo(null);

        usuarioRepository.insertar(u);

        String link = "http://localhost:8080/api/auth/verificar-email?token=" + token;

        enviarCorreoSeguro(
                u.getCorreo(),
                "Verifica tu cuenta",
                "Hola " + u.getNombre() +"Le damos la bienvenida a la Biblioteca Digital de Ingeniería en Materiales."+ ",\n\n"
                        + "Haz clic en el siguiente enlace para verificar tu correo:\n"
                        + link
        );
    }

    public String verificarCorreo(String token) {
        User u = usuarioRepository.buscarPorToken(token);

        if (u == null) {
            throw new IllegalArgumentException("Token inválido.");
        }

        if (u.getVerificationExpira() == null || LocalDateTime.now().isAfter(u.getVerificationExpira())) {
            throw new IllegalArgumentException("El token ha expirado.");
        }

        u.setEmailVerificado(true);
        u.setVerificationToken(null);
        u.setVerificationExpira(null);

        String rol = u.getRol() != null ? u.getRol().trim().toUpperCase() : "";

        if ("PROFESOR".equals(rol) || "DOCENTE".equals(rol)) {
            u.setEstado("PENDIENTE_APROBACION");
            usuarioRepository.actualizar(u);
            //Ojo es importante que el correo del administrador sea correcto para que reciba la notificación de aprobación pendiente
            enviarCorreoSeguro(
                    "libreriadigitalim@gmail.com", // correo real del administrador
                    "Aprobación pendiente de profesor",
                    "El usuario " + u.getNombre() + " " + u.getApellido()
                            + " (" + u.getCorreo() + ") ha verificado su correo y está pendiente de aprobación."
            );

            return "Correo verificado correctamente. Tu cuenta docente está pendiente de aprobación por el administrador.";
        }

        u.setEstado("ACTIVO");
        usuarioRepository.actualizar(u);

        return "Correo verificado correctamente. Tu cuenta ya está activa.";
    }

    public List<User> listarProfesoresPendientes() {
        return usuarioRepository.buscarPorEstadoYRol("PENDIENTE_APROBACION", "PROFESOR");
    }

    public void aprobarProfesor(Integer userId, Integer adminId) {
        User u = usuarioRepository.buscarPorId(userId);

        if (u == null) {
            throw new IllegalArgumentException("Usuario no encontrado.");
        }

        u.setEstado("ACTIVO");
        u.setAprobadoPor(adminId);
        u.setAprobadoAt(LocalDateTime.now());
        u.setRechazoMotivo(null);

        usuarioRepository.actualizar(u);

        enviarCorreoSeguro(
                u.getCorreo(),
                "Cuenta aprobada",
                "Hola " + u.getNombre() + ",\n\nTu cuenta de profesor ha sido aprobada correctamente."
        );
    }

    public void rechazarProfesor(Integer userId, Integer adminId, String motivo) {
        User u = usuarioRepository.buscarPorId(userId);

        if (u == null) {
            throw new IllegalArgumentException("Usuario no encontrado.");
        }

        u.setEstado("RECHAZADO");
        u.setAprobadoPor(adminId);
        u.setAprobadoAt(LocalDateTime.now());
        u.setRechazoMotivo(motivo);

        usuarioRepository.actualizar(u);

        enviarCorreoSeguro(
                u.getCorreo(),
                "Solicitud rechazada",
                "Hola " + u.getNombre() + ",\n\nTu solicitud fue rechazada."
                        + (motivo != null && !motivo.isBlank() ? "\nMotivo: " + motivo : "")
        );
    }

    private void enviarCorreoSeguro(String destino, String asunto, String cuerpo) {
        try {
            emailService.enviarCorreo(destino, asunto, cuerpo);
            System.out.println("Correo enviado correctamente a: " + destino);
        } catch (Exception e) {
            System.err.println("No se pudo enviar el correo a: " + destino);
            e.printStackTrace();
        }
    }
}