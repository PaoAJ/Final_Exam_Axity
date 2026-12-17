package com.axity.rentavehiculos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.axity.rentavehiculos.model.EstadoVehiculo;
import com.axity.rentavehiculos.model.Vehiculo;

import java.util.List;
import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    
    @Query("""
        SELECT v
        FROM Vehiculo v
        JOIN FETCH v.categoria c
        WHERE v.estadoActual = :estadoActual
        ORDER BY c.tarifaDiaria ASC, v.marca ASC, v.modelo ASC
    """)
    List<Vehiculo> findByEstadoWithCategoria(@Param("estadoActual") EstadoVehiculo estado);

    @Modifying(clearAutomatically = true,flushAutomatically = true)
    @Query("""
        UPDATE Vehiculo v
        SET v.estadoActual = :nuevoEstado
        WHERE v.id =:id
            AND v.estadoActual = :estadoEsperado
        """)
    int updateEstadoVehiculoR(
        @Param("id") Long id,
        @Param("estadoEsperado") EstadoVehiculo estado,
        @Param("nuevoEstado") EstadoVehiculo nuevEstadoVehiculo
    );

    @Query("""
        SELECT v FROM Vehiculo v
        JOIN FETCH v.categoria
        WHERE v.id = :id
        """)
    Optional<Vehiculo> findByIdWithCategoria(@Param("id") Long id); 

}


