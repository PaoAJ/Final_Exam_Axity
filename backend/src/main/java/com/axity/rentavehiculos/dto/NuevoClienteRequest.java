package com.axity.rentavehiculos.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NuevoClienteRequest (

    @NotBlank String nombreCompleto,
    @NotBlank String direccion,
    @NotNull LocalDate fechaNacimiento,
    @NotBlank String telefono
){}

    

