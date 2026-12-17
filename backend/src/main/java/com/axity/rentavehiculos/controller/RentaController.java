package com.axity.rentavehiculos.controller;

import com.axity.rentavehiculos.dto.FinalizarRentaResponse;
import com.axity.rentavehiculos.dto.InsertarRentaRequest;
import com.axity.rentavehiculos.dto.RentaResponse;
import com.axity.rentavehiculos.service.RentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rentas")
public class RentaController {

    private final RentaService rentaService;

    public RentaController(RentaService rentaService) {
        this.rentaService = rentaService;
    }

    @PostMapping
    public ResponseEntity<RentaResponse> crear(@Valid @RequestBody InsertarRentaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rentaService.insertarRenta(request));
    }

    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<FinalizarRentaResponse> finalizar(@PathVariable Long id) {
        return ResponseEntity.ok(rentaService.finalizarRenta(id));
    }
}
