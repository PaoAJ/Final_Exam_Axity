package com.axity.rentavehiculos.service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import com.axity.rentavehiculos.repository.ClienteRepository;
import com.axity.rentavehiculos.repository.RentaRepository;
import com.axity.rentavehiculos.repository.VehiculoRepository;
import com.axity.rentavehiculos.dto.RentaResponse;
import com.axity.rentavehiculos.model.Cliente;
import com.axity.rentavehiculos.model.EstadoRenta;
import com.axity.rentavehiculos.model.EstadoVehiculo;
import com.axity.rentavehiculos.model.Renta;
import com.axity.rentavehiculos.model.Vehiculo;
import com.axity.rentavehiculos.dto.FinalizarRentaResponse;
import com.axity.rentavehiculos.dto.InsertarRentaRequest;
import com.axity.rentavehiculos.dto.NuevoClienteRequest;

import jakarta.transaction.Transactional;

@Service
public class RentaService {

    private final RentaRepository rentaRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ClienteRepository clienteRepository;

    public RentaService(RentaRepository rentaRepository, VehiculoRepository vehiculoRepository,
            ClienteRepository clienteRepository) {
        this.rentaRepository = rentaRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public RentaResponse insertarRenta(InsertarRentaRequest rentaRequest) {
        boolean tieneId = rentaRequest.clienteId() != null;
        boolean tieneNuevo = rentaRequest.nuevoCliente() != null;
        if (tieneId == tieneNuevo) {
            throw new IllegalArgumentException(
                    "Debes enviar 'clienteId' o 'nuevoCliente', pero no ambos ni ninguno.");
        }

        if (rentaRequest.fechaFin().isBefore(rentaRequest.fechaInicio())) {
            throw new IllegalArgumentException(
                    "La fecha de fin no puede ser anterior a la fecha de inicio.");
        }

        Cliente cliente = resolverCliente(rentaRequest.clienteId(), rentaRequest.nuevoCliente());

        int actualizados = vehiculoRepository.updateEstadoVehiculoR(
                rentaRequest.vehiculoId(),
                EstadoVehiculo.DISPONIBLE,
                EstadoVehiculo.RENTADO);
        if (actualizados == 0) {
            if (!vehiculoRepository.existsById(rentaRequest.vehiculoId())) {
                throw new IllegalArgumentException("Vehículo no encontrado: " + rentaRequest.vehiculoId());
            }
            throw new IllegalStateException("El vehículo ya no disponible.");
        }

        Vehiculo vehiculo = vehiculoRepository.findByIdWithCategoria(rentaRequest.vehiculoId())
                .orElseThrow(
                        () -> new IllegalArgumentException("Vehículo no encontrado: " + rentaRequest.vehiculoId()));

        long dias = Math.max(1, ChronoUnit.DAYS.between(rentaRequest.fechaInicio(), rentaRequest.fechaFin()));
        BigDecimal tarifaDiaria = vehiculo.getCategoria().getTarifaDiaria();
        BigDecimal total = tarifaDiaria.multiply(BigDecimal.valueOf(dias));

        Renta renta = rentaRepository.save(
                new Renta(vehiculo, cliente, rentaRequest.fechaInicio(), rentaRequest.fechaFin(), tarifaDiaria, total));

        return new RentaResponse(
                vehiculo.getId(),
                renta.getId(),
                vehiculo.getPlaca(),
                cliente.getId(),
                cliente.getNombreCompleto(),
                renta.getFechaCreacion(),
                renta.getFechaInicio(),
                renta.getFechaFin(),
                renta.getTarifaDiaria(),
                renta.getTotal(),
                renta.getEstadoRenta());
    }

    private Cliente resolverCliente(Long clienteId, NuevoClienteRequest nuevo) {
        if (clienteId != null) {
            return clienteRepository.findById(clienteId)
                    .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado: " + clienteId));
        }

        Cliente cliente = new Cliente(
                nuevo.nombreCompleto(),
                nuevo.direccion(),
                nuevo.fechaNacimiento(),
                nuevo.telefono());
        return clienteRepository.save(cliente);
    }

    @Transactional
    public FinalizarRentaResponse finalizarRenta(Long rentaId) {
        Renta renta = rentaRepository.findByIdWithVehiculo(rentaId)
                .orElseThrow(() -> new IllegalArgumentException("Renta no encontrada: " + rentaId));

        Long vehiculoId = renta.getVehiculo().getId();
        String placa = renta.getVehiculo().getPlaca();

        int rentasActualizadas = rentaRepository.actualizarEstadoSiCoincide(
                rentaId,
                EstadoRenta.ACTIVA,
                EstadoRenta.FINALIZADA);
        if (rentasActualizadas == 0) {
            throw new IllegalStateException(
                    "La renta " + rentaId + " no está en estado ACTIVA y no puede finalizarse.");
        }

        int vehiculosActualizados = vehiculoRepository.updateEstadoVehiculoR(
                vehiculoId,
                EstadoVehiculo.RENTADO,
                EstadoVehiculo.DISPONIBLE);
        if (vehiculosActualizados == 0) {
            throw new IllegalStateException(
                    "El vehículo " + placa + " no se encuentra en estado RENTADO.");
        }

        return new FinalizarRentaResponse(
                rentaId,
                EstadoRenta.FINALIZADA,
                vehiculoId,
                placa,
                EstadoVehiculo.DISPONIBLE);
    }

}
