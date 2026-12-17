package com.axity.rentavehiculos.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;

public record InsertarRentaRequest(
    @NotNull Long vehiculoId,
    Long clienteId,
    @Valid NuevoClienteRequest nuevoCliente,
    @NotNull LocalDate fechaInicio,
    @NotNull LocalDate fechaFin
) {
    
}
