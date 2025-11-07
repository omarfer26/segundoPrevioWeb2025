package com.ufps.prueba.services;

import com.ufps.prueba.entities.estado;
import com.ufps.prueba.repositories.estadoRepository;
import com.ufps.prueba.services.estadoServices;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class estadoServices {

    private final estadoRepository estadoRepo;

    public estadoServices(estadoRepository estadoRepo) {
        this.estadoRepo = estadoRepo;
    }

    public List<estado> listar() {
        return estadoRepo.findAll();
    }

    public estado obtenerPorId(Integer id) {
        return estadoRepo.findById(id).orElse(null);
    }
}
