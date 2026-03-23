package org.example.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Configuration
public class AdminBootstrapConfig {

    @Bean
    public CommandLineRunner bootstrapAdmin(
            JdbcTemplate jdbcTemplate,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            String correoAdmin = "ingenieriamaterialesfiq@gmail.com";
            String clavePlana = "FIQ2026-2026";
            String claveHash = passwordEncoder.encode(clavePlana);

            Integer count = jdbcTemplate.queryForObject(
                    "select count(*) from usuarios where lower(usu_correo) = lower(?)",
                    Integer.class,
                    correoAdmin
            );

            if (count != null && count > 0) {
                jdbcTemplate.update("""
                    update usuarios
                    set usu_nombre = ?,
                        usu_apellido = ?,
                        usu_contrasenia = ?,
                        usu_rol = ?,
                        usu_estado = ?,
                        usu_email_verificado = ?,
                        usu_verification_token = null,
                        usu_verification_expira = null,
                        usu_rechazo_motivo = null,
                        usu_aprobado_at = ?
                    where lower(usu_correo) = lower(?)
                """,
                        "Administrador",
                        "Sistema",
                        claveHash,
                        "ADMIN",
                        "ACTIVO",
                        true,
                        Timestamp.valueOf(LocalDateTime.now()),
                        correoAdmin
                );

                System.out.println("ADMIN ACTUALIZADO -> correo: " + correoAdmin + " | clave: " + clavePlana);
            } else {
                jdbcTemplate.update("""
                    insert into usuarios (
                        usu_id,
                        usu_nombre,
                        usu_apellido,
                        usu_correo,
                        usu_contrasenia,
                        usu_rol,
                        usu_semestre,
                        usu_email_verificado,
                        usu_estado,
                        usu_verification_token,
                        usu_verification_expira,
                        usu_aprobado_por,
                        usu_aprobado_at,
                        usu_rechazo_motivo
                    ) values (
                        nextval('seq_user'),
                        ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?
                    )
                """,
                        "Administrador",
                        "Sistema",
                        correoAdmin,
                        claveHash,
                        "ADMIN",
                        null,
                        true,
                        "ACTIVO",
                        null,
                        null,
                        null,
                        Timestamp.valueOf(LocalDateTime.now()),
                        null
                );

                System.out.println("ADMIN CREADO -> correo: " + correoAdmin + " | clave: " + clavePlana);
            }
        };
    }
}