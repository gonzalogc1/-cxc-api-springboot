package com.example.demo.features.ventas.controller;

import com.example.demo.core.entidades.Venta;
import com.example.demo.features.ventas.service.VentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ventas")
@Tag(name = "Ventas", description = "Operaciones para la gestión de ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @GetMapping
    @Operation(summary = "Listar todas las ventas")
    public List<Venta> getAll() {
        return ventaService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar una venta por ID")
    public Venta findById(@PathVariable Integer id) {
        return ventaService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar una nueva venta")
    public Venta save(@RequestBody Venta venta) {
        return ventaService.save(venta);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una venta por ID")
    public void delete(@PathVariable Integer id) {
        ventaService.delete(id);
    }
}
