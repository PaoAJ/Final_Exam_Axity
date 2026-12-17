package com.axity.rentavehiculos.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column
    private BigDecimal tarifaDiaria;

    protected Categoria() {}

    public Long getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }

    public BigDecimal getTarifaDiaria() {
        return tarifaDiaria;
    }

}
