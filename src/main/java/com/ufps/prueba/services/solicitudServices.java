package com.ufps.prueba.services;

import org.springframework.stereotype.Service;

import com.ufps.prueba.dto.solicitudDTO;
import com.ufps.prueba.dto.solicitudRegistroDTO;
import com.ufps.prueba.entities.estado;
import com.ufps.prueba.entities.persona;
import com.ufps.prueba.entities.solicitud;
import com.ufps.prueba.repositories.solicitudRepository;

import java.util.List;

@Service
public class solicitudServices {

    private final solicitudRepository repo;
    private final personaServices personaService;
    private final estadoServices estadoService;

    public solicitudServices(solicitudRepository repo, personaServices personaService, estadoServices estadoService) {
        this.repo = repo;
        this.personaService = personaService;
        this.estadoService = estadoService;
    }

    public solicitud registrarSolicitud(solicitudRegistroDTO dto) {

        persona solicitante = personaService.buscarPorId(dto.solicitanteId());
        persona codeudor    = personaService.buscarPorId(dto.codeudorId());

        if (solicitante.getId().equals(codeudor.getId())) {
            throw new RuntimeException("Solicitante y codeudor no pueden ser iguales");
        }
        
        estado estado = estadoService.obtenerPorId(1);

        solicitud solicitud = new solicitud();
        solicitud.setFecha(dto.fecha());
        solicitud.setSolicitante(solicitante);
        solicitud.setCodeudor(codeudor);
        solicitud.setValor(dto.valor());
        solicitud.setObservacion(dto.observacion());
        solicitud.setEstado(estado);

        solicitud.setRadicado("SOL" + System.currentTimeMillis());

        return repo.save(solicitud);
    }

    public List<solicitudDTO> listar() {
        return repo.findAll()
                .stream()
                .map(s -> new solicitudDTO(
                        s.getId(),
                        s.getFecha(),
                        s.getSolicitante().getNombre(),
                        s.getCodeudor().getNombre(),
                        s.getEstado().getDescripcion(),
                        s.getRadicado()
                )).toList();
    }

    public solicitud obtenerPorId(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));
    }
}
