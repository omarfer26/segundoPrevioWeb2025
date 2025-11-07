package com.ufps.prueba.entities;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "validacion")
public class validacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, length = 10)
    private String codigo;

    @Column(unique = true, length = 100)
    private String token;

    @ManyToOne
    @JoinColumn(name = "solicitud_id")
    private solicitud solicitud;

    @Column(length = 50)
    private String email;
}
