package com.axity.rentavehiculos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.axity.rentavehiculos.model.EstadoVehiculo;
import com.axity.rentavehiculos.model.Vehiculo;

import java.util.List;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    
    @Query("""
        SELECT v
        FROM Vehiculo v
        JOIN FETCH v.categoria c
        WHERE v.estadoActual = :estadoActual
        ORDER BY c.tarifaDiaria ASC, v.marca ASC, v.modelo ASC
    """)
    List<Vehiculo> findByEstadoWithCategoria(@Param("estadoActual") EstadoVehiculo estado);

}
