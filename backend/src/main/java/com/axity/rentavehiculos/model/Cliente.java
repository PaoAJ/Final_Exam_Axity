package com.axity.rentavehiculos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombreCompleto;

    @Column
    private String direccion;

    @Column
    private LocalDate fechaNacimiento;

    @Column
    private String telefono;

    protected Cliente() {
    }

    public Cliente (String nombreCompleto, String direccion, LocalDate fechaNacimiento, String telefono){
        this.nombreCompleto = nombreCompleto;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
    }

    public Long getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setNombreCompleto() {
    }

    public void setDireccion() {
    }

    public void setFechaNacimiento() {
    }

    public void setTelefono() {
    }

}
