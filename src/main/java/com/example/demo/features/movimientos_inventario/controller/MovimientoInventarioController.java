package com.example.demo.features.movimientos_inventario.controller;

import com.example.demo.core.entidades.MovimientoInventario;
import com.example.demo.features.movimientos_inventario.service.MovimientoInventarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimientos-inventario")
@Tag(name = "Movimientos de Inventario", description = "Operaciones para la gestión de movimientos de inventario")
public class MovimientoInventarioController {

    @Autowired
    private MovimientoInventarioService movimientoInventarioService;

    @GetMapping
    @Operation(summary = "Listar todos los movimientos de inventario")
    public List<MovimientoInventario> getAll() {
        return movimientoInventarioService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un movimiento de inventario por ID")
    public MovimientoInventario findById(@PathVariable Integer id) {
        return movimientoInventarioService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar un nuevo movimiento de inventario")
    public MovimientoInventario save(@RequestBody MovimientoInventario movimientoInventario) {
        return movimientoInventarioService.save(movimientoInventario);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un movimiento de inventario por ID")
    public void delete(@PathVariable Integer id) {
        movimientoInventarioService.delete(id);
    }
}
