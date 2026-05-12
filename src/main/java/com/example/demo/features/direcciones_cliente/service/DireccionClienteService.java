package com.example.demo.features.direcciones_cliente.service;

import com.example.demo.core.entidades.DireccionCliente;

import java.util.List;

public interface DireccionClienteService {
    List<DireccionCliente> getAll();
    DireccionCliente findById(Integer id);
    DireccionCliente save(DireccionCliente direccionCliente);
    void delete(Integer id);
}
