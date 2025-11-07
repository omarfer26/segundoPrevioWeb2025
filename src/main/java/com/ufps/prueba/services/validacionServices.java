package com.ufps.prueba.services;

import com.ufps.prueba.entities.solicitud;
import com.ufps.prueba.entities.validacion;
import com.ufps.prueba.repositories.solicitudRepository;
import com.ufps.prueba.repositories.validacionRepository;
import com.ufps.prueba.services.validacionServices;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class validacionServices {

    private validacionRepository validacionRepo = null;
    private solicitudRepository solicitudRepo = null;

    public validacionServices(validacionRepository validacionRepo, solicitudRepository solicitudRepo) {
        this.validacionRepo = validacionRepo;
        this.solicitudRepo = solicitudRepo;
    }

    public validacion generarValidacion(Integer solicitudId, String email) {

        solicitud s = solicitudRepo.findById(solicitudId)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));

        validacion v = new validacion();
        v.setSolicitud(s);
        v.setEmail(email);
        v.setCodigo(UUID.randomUUID().toString().substring(0, 6)); // Código aleatorio corto

        return validacionRepo.save(v);
    }
    
    public validacion buscarPorCodigo(Integer codigo) {
        return validacionRepo.findById(codigo).orElse(null);
    }
}
