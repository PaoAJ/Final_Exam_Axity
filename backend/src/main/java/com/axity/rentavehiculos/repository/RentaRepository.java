package com.axity.rentavehiculos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.axity.rentavehiculos.model.EstadoRenta;
import com.axity.rentavehiculos.model.Renta;

import java.util.Optional;


public interface RentaRepository extends JpaRepository<Renta, Long>{
@Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
        UPDATE Renta r
        SET r.estado = :nuevoEstado
        WHERE r.id = :id
          AND r.estado = :estadoEsperado
    """)
    int actualizarEstadoSiCoincide(
        @Param("id") Long id,
        @Param("estadoEsperado") EstadoRenta estadoEsperado,
        @Param("nuevoEstado") EstadoRenta nuevoEstado
    );

    @Query("""
        SELECT r FROM Renta r
        JOIN FETCH r.vehiculo
        WHERE r.id = :id
    """)
    Optional<Renta> findByIdWithVehiculo(@Param("id") Long id);
}
