package com.axity.rentavehiculos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

import com.axity.rentavehiculos.model.EstadoRenta;

public record RentaResponse(
    Long id,
    Long vehiculoId,
    String placa,
    Long clienteId,
    String clienteNombre,
    OffsetDateTime fechaCreacion,
    LocalDate fechaInicio,
    LocalDate fechaFin,
    BigDecimal tarifaDiaria,
    BigDecimal total,
    EstadoRenta estado
) {
}  
