package com.ufps.prueba.services;


import org.springframework.stereotype.Service;

import com.ufps.prueba.entities.estado;
import com.ufps.prueba.repositories.estadoRepository;

@Service
public class estadoServices {

    private final estadoRepository repo;

    public estadoServices(estadoRepository repo) {
        this.repo = repo;
    }

    public estado obtenerPorId(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado no encontrado"));
    }
}
