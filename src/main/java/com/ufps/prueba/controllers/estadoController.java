package com.ufps.prueba.controllers;

import com.ufps.prueba.entities.estado;
import com.ufps.prueba.services.estadoServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estado")
public class estadoController {

    private final estadoServices estadoService;

    public estadoController(estadoServices estadoService) {
        this.estadoService = estadoService;
    }

    @GetMapping
    public List<estado> listar() {
        return estadoService.listar();
    }

    @GetMapping("/{id}")
    public estado obtenerPorId(@PathVariable Integer id) {
        return estadoService.obtenerPorId(id);
    }
}
