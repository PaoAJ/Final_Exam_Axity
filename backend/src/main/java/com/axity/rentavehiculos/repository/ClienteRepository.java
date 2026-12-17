package com.axity.rentavehiculos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.axity.rentavehiculos.model.Cliente;


public interface ClienteRepository extends JpaRepository<Cliente, Long>{
}
