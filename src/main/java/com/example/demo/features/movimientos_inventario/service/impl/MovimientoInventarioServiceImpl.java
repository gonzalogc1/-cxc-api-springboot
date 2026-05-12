package com.example.demo.features.movimientos_inventario.service.impl;

import com.example.demo.core.entidades.MovimientoInventario;
import com.example.demo.features.movimientos_inventario.repository.MovimientoInventarioRepository;
import com.example.demo.features.movimientos_inventario.service.MovimientoInventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimientoInventarioServiceImpl implements MovimientoInventarioService {

    @Autowired
    private MovimientoInventarioRepository movimientoInventarioRepository;

    @Override
    public List<MovimientoInventario> getAll() {
        return movimientoInventarioRepository.findAll();
    }

    @Override
    public MovimientoInventario findById(Integer id) {
        return movimientoInventarioRepository.findById(id).orElse(null);
    }

    @Override
    public MovimientoInventario save(MovimientoInventario movimientoInventario) {
        return movimientoInventarioRepository.save(movimientoInventario);
    }

    @Override
    public void delete(Integer id) {
        movimientoInventarioRepository.deleteById(id);
    }
}
