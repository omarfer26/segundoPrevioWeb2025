package com.ufps.prueba.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "estado")
public class estado {

    @Id
    private Integer id;

    @Column(length = 20, nullable = false)
    private String descripcion;
}
