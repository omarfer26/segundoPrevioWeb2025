package com.ufps.prueba.entities;

import java.time.LocalDate;

import jakarta.persistence.*;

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

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public persona getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(persona solicitante) {
        this.solicitante = solicitante;
    }

    public persona getCodeudor() {
        return codeudor;
    }

    public void setCodeudor(persona codeudor) {
        this.codeudor = codeudor;
    }

    public estado getEstado() {
        return estado;
    }

    public void setEstado(estado estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getRadicado() {
        return radicado;
    }

    public void setRadicado(String radicado) {
        this.radicado = radicado;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
