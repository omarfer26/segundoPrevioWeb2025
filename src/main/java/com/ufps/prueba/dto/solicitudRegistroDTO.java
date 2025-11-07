package com.ufps.prueba.dto;

import java.time.LocalDate;

public record solicitudRegistroDTO(
        LocalDate fecha,
        Integer solicitanteId,
        Integer codeudorId,
        Double valor,
        String observacion
) {}
