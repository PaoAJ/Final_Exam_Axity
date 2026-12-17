package com.axity.rentavehiculos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.axity.rentavehiculos.model.Cliente;
import java.util.List;


public interface ClienteRepository extends JpaRepository<Cliente, Long>{
    List<Cliente> findAllByOrderByNombreCompletoAsc();
}
