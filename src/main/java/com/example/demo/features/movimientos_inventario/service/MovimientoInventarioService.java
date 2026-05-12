package com.example.demo.features.movimientos_inventario.service;

import com.example.demo.core.entidades.MovimientoInventario;

import java.util.List;

public interface MovimientoInventarioService {
    List<MovimientoInventario> getAll();
    MovimientoInventario findById(Integer id);
    MovimientoInventario save(MovimientoInventario movimientoInventario);
    void delete(Integer id);
}
