package com.ufps.prueba.services;

import com.ufps.prueba.entities.solicitud;
import com.ufps.prueba.entities.validacion;
import com.ufps.prueba.repositories.solicitudRepository;
import com.ufps.prueba.repositories.validacionRepository;
import com.ufps.prueba.services.validacionServices;
import org.springframework.stereotype.Service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;


import java.util.UUID;

@Service
public class validacionServices {

    private final validacionRepository validacionRepo;
    private final solicitudRepository solicitudRepo;
    private final JavaMailSender mailSender; // 👈 Nuevo

    public validacionServices(validacionRepository validacionRepo, solicitudRepository solicitudRepo, JavaMailSender mailSender) {
        this.validacionRepo = validacionRepo;
        this.solicitudRepo = solicitudRepo;
        this.mailSender = mailSender;
    }

    public validacion generarValidacion(Integer solicitudId, String email) {
        solicitud s = solicitudRepo.findById(solicitudId)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));

        validacion v = new validacion();
        v.setSolicitud(s);
        v.setEmail(email);
        v.setCodigo(UUID.randomUUID().toString().substring(0, 6));

        validacion saved = validacionRepo.save(v);

        enviarCorreo(email, saved.getCodigo()); // 👈 Aquí se envía el mail

        return saved;
    }

    private void enviarCorreo(String destino, String codigo) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(destino);
        message.setSubject("Código de validación de solicitud");
        message.setText("Tu código de validación es: " + codigo);
        mailSender.send(message);
    }
}
