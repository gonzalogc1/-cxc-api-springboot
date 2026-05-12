package com.example.demo.features.proveedores.service;

import com.example.demo.core.entidades.Proveedor;

import java.util.List;

public interface ProveedorService {
    List<Proveedor> getAll();
    Proveedor findById(Integer id);
    Proveedor save(Proveedor proveedor);
    void delete(Integer id);
}
