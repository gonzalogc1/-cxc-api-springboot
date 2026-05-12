package com.example.demo.features.detalle_ventas.service;

import com.example.demo.core.entidades.DetalleVenta;

import java.util.List;

public interface DetalleVentaService {
    List<DetalleVenta> getAll();
    DetalleVenta findById(Integer id);
    DetalleVenta save(DetalleVenta detalleVenta);
    void delete(Integer id);
}
