package com.ufps.prueba.dto;

import java.time.LocalDate;

public record solicitudDTO(
        Integer id,
        LocalDate fecha,
        String solicitante,
        String codeudor,
        String estado,
        String radicado
) {}
