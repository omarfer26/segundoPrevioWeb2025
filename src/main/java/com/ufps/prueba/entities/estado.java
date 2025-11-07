package com.ufps.prueba.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "estado")
public class estado {

    @Id
    private Integer id;

    @Column(length = 20, nullable = false)
    private String descripcion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
