package com.ufps.prueba.controllers;

import com.ufps.prueba.entities.persona;
import com.ufps.prueba.services.personaServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persona")
public class personaController {

    private final personaServices personaService;

    public personaController(personaServices personaService) {
        this.personaService = personaService;
    }

    @PostMapping
    public persona guardar(@RequestBody persona p) {
        return personaService.guardar(p);
    }

    @GetMapping
    public List<persona> listar() {
        return personaService.listar();
    }

    @GetMapping("/{id}")
    public persona obtenerPorId(@PathVariable Integer id) {
        return personaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public persona actualizar(@PathVariable Integer id, @RequestBody persona p) {
        return personaService.actualizar(id, p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        personaService.eliminar(id);
    }
}
