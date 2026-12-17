package com.axity.rentavehiculos.service;

import com.axity.rentavehiculos.dto.ClienteResponse;
import com.axity.rentavehiculos.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional(readOnly = true)
    public List<ClienteResponse> listarClientes() {
        return clienteRepository.findAllByOrderByNombreCompletoAsc()
            .stream()
            .map(c -> new ClienteResponse(
                c.getId(),
                c.getNombreCompleto(),
                c.getDireccion(),
                c.getFechaNacimiento(),
                c.getTelefono()
            ))
            .toList();
    }
}