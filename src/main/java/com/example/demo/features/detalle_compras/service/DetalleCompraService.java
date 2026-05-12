package com.example.demo.features.detalle_compras.service;

import com.example.demo.core.entidades.DetalleCompra;

import java.util.List;

public interface DetalleCompraService {
    List<DetalleCompra> getAll();
    DetalleCompra findById(Integer id);
    DetalleCompra save(DetalleCompra detalleCompra);
    void delete(Integer id);
}
