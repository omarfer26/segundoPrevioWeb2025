package com.ufps.prueba.services;

import com.ufps.prueba.entities.persona;
import com.ufps.prueba.repositories.personaRepository;
import org.springframework.stereotype.Service;

@Service
public class personaServices {

    private personaRepository repo = null;

    public personaServices(personaRepository repo) {
        this.repo = repo;
    }

    public persona obtenerPorId(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));
    }
}
