package com.axity.rentavehiculos.dto;

import java.math.BigDecimal;

public record VehiculoCatalogoResponse(
    Long id,
    String placa,
    String marca,
    String modelo,
    Short anio,
    Short pasajeros,
    String categoria,
    BigDecimal tarifaDiaria
) {}