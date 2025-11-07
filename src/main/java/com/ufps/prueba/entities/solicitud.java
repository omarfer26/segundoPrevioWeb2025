package com.ufps.prueba.entities;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "solicitud")
public class solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "solicitante_id")
    private persona solicitante;

    @ManyToOne
    @JoinColumn(name = "codeudor_id")
    private persona codeudor;

    @ManyToOne
    @JoinColumn(name = "estado_id")
    private estado estado;

    @Column(columnDefinition = "TEXT")
    private String observacion;

    @Column(length = 10)
    private String radicado;

    private Double valor;
}
