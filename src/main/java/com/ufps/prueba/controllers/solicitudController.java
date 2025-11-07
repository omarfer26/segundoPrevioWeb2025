package com.ufps.prueba.controllers;

import com.ufps.prueba.dto.solicitudDTO;
import com.ufps.prueba.dto.solicitudRegistroDTO;
import com.ufps.prueba.entities.solicitud;
import com.ufps.prueba.services.solicitudServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitud")
public class solicitudController {

    private final solicitudServices solicitudService;

    public solicitudController(solicitudServices solicitudService) {
        this.solicitudService = solicitudService;
    }

    @PostMapping
    public solicitud registrarSolicitud(@RequestBody solicitudRegistroDTO dto) {
        return solicitudService.registrarSolicitud(dto);
    }

    @GetMapping
    public List<solicitudDTO> listar() {
        return solicitudService.listar();
    }

    @GetMapping("/{id}")
    public solicitud obtenerPorId(@PathVariable Integer id) {
        return solicitudService.obtenerPorId(id);
    }
}
