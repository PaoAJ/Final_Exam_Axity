package com.axity.rentavehiculos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "rentas")
public class Renta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehiculo_id", nullable = false)
    private Vehiculo vehiculo;

    @Column
    private OffsetDateTime fechaCreacion;

    @Column
    private LocalDate fechaInicio;

    @Column
    private LocalDate fechaFin;

    @Column
    private BigDecimal tarifaDiaria;

    @Column
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoRenta estado;

    protected Renta(){

    }

    public Renta(Vehiculo vehiculo, Cliente cliente, LocalDate fechaInicio, LocalDate fechaFin, BigDecimal tarifaDiaria, BigDecimal total){
        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.fechaCreacion = OffsetDateTime.now();
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.tarifaDiaria = tarifaDiaria;
        this.total = total;
        this.estado = EstadoRenta.ACTIVA;
    }

    /* Getters */
    public Long getId(){
        return id;
    }
    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public OffsetDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public BigDecimal getTarifaDiaria() {
        return tarifaDiaria;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public EstadoRenta getEstadoRenta() {
        return estado;
    }

    /* Setters */
    public void setVehiculo() {
    }

    public void setCliente() {
    }

    public void setFechaCreacion() {
    }

    public void setFechaInicio() {
    }

    public void setFechaFin() {
    }

    public void setTarifaDiaria() {
    }

    public void setTotal() {
    }

    public void setEstadoRenta() {
    }

}
