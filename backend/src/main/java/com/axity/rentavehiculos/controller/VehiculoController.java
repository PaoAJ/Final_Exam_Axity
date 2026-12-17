package com.axity.rentavehiculos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.axity.rentavehiculos.dto.VehiculoCatalogoResponse;
import com.axity.rentavehiculos.service.VehiculoService;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {
    
    private final VehiculoService vehiculoService;

    public VehiculoController(VehiculoService vehiculoService){
        this.vehiculoService = vehiculoService;
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<VehiculoCatalogoResponse>> listarDisponibles() {
        return ResponseEntity.ok(vehiculoService.obtenerCatalogoDisponible());
    }
}
