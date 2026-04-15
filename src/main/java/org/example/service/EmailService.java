package org.example.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String remitente;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarCorreo(String destino, String asunto, String cuerpo) {
        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo de destino es obligatorio.");
        }

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setFrom(remitente);
        msg.setTo(destino.trim());
        msg.setSubject(asunto);
        msg.setText(cuerpo);
        mailSender.send(msg);
    }
}