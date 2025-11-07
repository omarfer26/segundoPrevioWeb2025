package com.ufps.prueba.entities;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "persona")
public class persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 10, nullable = false)
    private String documento;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 100)
    private String email;

    @Column(length = 50)
    private String telefono;

    private LocalDate fechaNacimiento;
}
