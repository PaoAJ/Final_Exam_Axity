package com.axity.rentavehiculos.dto;

import java.time.LocalDate;

public record ClienteResponse(
    Long id,
    String nombreCompleto,
    String direccion,
    LocalDate fechaNacimiento,
    String telefono
) {
    
}
