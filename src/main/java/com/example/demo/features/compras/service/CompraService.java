package com.example.demo.features.compras.service;

import com.example.demo.core.entidades.Compra;

import java.util.List;

public interface CompraService {
    List<Compra> getAll();
    Compra findById(Integer id);
    Compra save(Compra compra);
    void delete(Integer id);
}
