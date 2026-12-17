package com.axity.rentavehiculos.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    @NotBlank String username, 
    @NotBlank String password
) 
{}
