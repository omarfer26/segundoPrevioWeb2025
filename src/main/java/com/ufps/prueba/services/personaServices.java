package com.ufps.prueba.services;

import com.ufps.prueba.entities.persona;
import com.ufps.prueba.repositories.personaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class personaServices {

    private final personaRepository personaRepository;

    public personaServices(personaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public List<persona> listar() {
        return personaRepository.findAll();
    }

    public persona buscarPorId(Integer id) {
        return personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));
    }

    public persona guardar(persona p) {
        return personaRepository.save(p);
    }

    public persona actualizar(Integer id, persona p) {
        persona personaExistente = buscarPorId(id);
        personaExistente.setDocumento(p.getDocumento());
        personaExistente.setNombre(p.getNombre());
        personaExistente.setEmail(p.getEmail());
        personaExistente.setTelefono(p.getTelefono());
        personaExistente.setFechaNacimiento(p.getFechaNacimiento());
        return personaRepository.save(personaExistente);
    }

    public void eliminar(Integer id) {
        personaRepository.deleteById(id);
    }
}
