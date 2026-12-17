package com.axity.rentavehiculos.dto;

public record AuthResponse(
    String token,
    String tipo,
     String username
    ) 
     {}
