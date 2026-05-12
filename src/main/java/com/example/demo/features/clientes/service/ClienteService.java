package com.example.demo.features.clientes.service;

import com.example.demo.core.entidades.Cliente;

import java.util.List;

public interface ClienteService {
    List<Cliente> getAll();
    Cliente findById(Integer id);
    Cliente save(Cliente cliente);
    void delete(Integer id);
}
