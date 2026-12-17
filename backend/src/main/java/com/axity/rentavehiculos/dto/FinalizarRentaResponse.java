package com.axity.rentavehiculos.dto;

import com.axity.rentavehiculos.model.EstadoRenta;
import com.axity.rentavehiculos.model.EstadoVehiculo;

public record FinalizarRentaResponse (
    Long rentaId,
    EstadoRenta estadoRenta,
    Long vehiculoId,
    String placa,
    EstadoVehiculo estadoVehiculo
){ }
