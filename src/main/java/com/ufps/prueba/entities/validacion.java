package com.ufps.prueba.entities;

import jakarta.persistence.*;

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

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public solicitud getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(solicitud solicitud) {
        this.solicitud = solicitud;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
