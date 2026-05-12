package com.example.demo.features.productos.service;

import com.example.demo.core.entidades.Producto;

import java.util.List;

public interface ProductoService {
    List<Producto> getAll();
    Producto findById(Integer id);
    Producto save(Producto producto);
    void delete(Integer id);
}
