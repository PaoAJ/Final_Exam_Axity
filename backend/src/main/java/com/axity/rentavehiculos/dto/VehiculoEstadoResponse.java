package com.axity.rentavehiculos.dto;

import com.axity.rentavehiculos.model.EstadoVehiculo;

public record VehiculoEstadoResponse(
        Long id,
        EstadoVehiculo estadoActual) {
}
