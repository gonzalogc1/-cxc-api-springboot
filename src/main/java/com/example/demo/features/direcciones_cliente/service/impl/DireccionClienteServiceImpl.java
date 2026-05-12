package com.example.demo.features.direcciones_cliente.service.impl;

import com.example.demo.core.entidades.DireccionCliente;
import com.example.demo.features.direcciones_cliente.repository.DireccionClienteRepository;
import com.example.demo.features.direcciones_cliente.service.DireccionClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DireccionClienteServiceImpl implements DireccionClienteService {

    @Autowired
    private DireccionClienteRepository direccionClienteRepository;

    @Override
    public List<DireccionCliente> getAll() {
        return direccionClienteRepository.findAll();
    }

    @Override
    public DireccionCliente findById(Integer id) {
        return direccionClienteRepository.findById(id).orElse(null);
    }

    @Override
    public DireccionCliente save(DireccionCliente direccionCliente) {
        return direccionClienteRepository.save(direccionCliente);
    }

    @Override
    public void delete(Integer id) {
        direccionClienteRepository.deleteById(id);
    }
}
