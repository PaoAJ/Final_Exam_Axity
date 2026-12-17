package com.axity.rentavehiculos.security;

import org.springframework.stereotype.Service;
import com.axity.rentavehiculos.repository.EmpleadoRepository;
import com.axity.rentavehiculos.model.Empleado;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.User;

@Service
public class EmpleadoUserDetailsService implements UserDetailsService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoUserDetailsService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Empleado emp = empleadoRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        return User.withUsername(emp.getUsername())
            .password(emp.getPassword()) 
            .roles(emp.getRol())         
            .build();
    }
}