package com.example.demo.features.direcciones_cliente.repository;

import com.example.demo.core.entidades.DireccionCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DireccionClienteRepository extends JpaRepository<DireccionCliente, Integer> {
}
