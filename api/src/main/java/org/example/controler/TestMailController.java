package org.example.controler;

import org.example.service.EmailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestMailController {

    private final EmailService emailService;

    public TestMailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/correo")
    public String probarCorreo() {
        emailService.enviarCorreo(
                "destino@correo.com",
                "Prueba Spring Boot",
                "Este es un correo de prueba"
        );
        return "Correo enviado";
    }
}
