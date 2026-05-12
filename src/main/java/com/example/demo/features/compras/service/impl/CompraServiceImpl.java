package com.example.demo.features.compras.service.impl;

import com.example.demo.core.entidades.Compra;
import com.example.demo.features.compras.repository.CompraRepository;
import com.example.demo.features.compras.service.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompraServiceImpl implements CompraService {

    @Autowired
    private CompraRepository compraRepository;

    @Override
    public List<Compra> getAll() {
        return compraRepository.findAll();
    }

    @Override
    public Compra findById(Integer id) {
        return compraRepository.findById(id).orElse(null);
    }

    @Override
    public Compra save(Compra compra) {
        return compraRepository.save(compra);
    }

    @Override
    public void delete(Integer id) {
        compraRepository.deleteById(id);
    }
}
