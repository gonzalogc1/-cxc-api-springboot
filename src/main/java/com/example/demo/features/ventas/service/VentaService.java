package com.example.demo.features.ventas.service;

import com.example.demo.core.entidades.Venta;

import java.util.List;

public interface VentaService {
    List<Venta> getAll();
    Venta findById(Integer id);
    Venta save(Venta venta);
    void delete(Integer id);
}
