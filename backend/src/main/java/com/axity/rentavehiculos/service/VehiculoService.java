package com.axity.rentavehiculos.service;

import com.axity.rentavehiculos.dto.VehiculoCatalogoResponse;
import com.axity.rentavehiculos.dto.VehiculoEstadoResponse;
import com.axity.rentavehiculos.model.EstadoVehiculo;
import com.axity.rentavehiculos.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;

    public VehiculoService(VehiculoRepository vehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
    }

    @Transactional
    public List<VehiculoCatalogoResponse> obtenerCatalogoDisponible() {
        return vehiculoRepository.findByEstadoWithCategoria(EstadoVehiculo.DISPONIBLE)
            .stream()
            .map(v -> new VehiculoCatalogoResponse(
                v.getId(),
                v.getPlaca(),
                v.getMarca(),
                v.getModelo(),
                v.getAnio(),
                v.getPasajeros(),
                v.getCategoria().getNombre(),
                v.getCategoria().getTarifaDiaria()
            ))
            .toList();
    }


}
