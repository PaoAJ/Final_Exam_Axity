package com.axity.rentavehiculos.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.axity.rentavehiculos.model.Empleado;
import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    Optional<Empleado> findByUsername(String username);
}