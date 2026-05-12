package com.example.demo.features.detalle_ventas.controller;

import com.example.demo.core.entidades.DetalleVenta;
import com.example.demo.features.detalle_ventas.service.DetalleVentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/detalle-ventas")
@Tag(name = "Detalle de Ventas", description = "Operaciones para la gestión de detalles de ventas")
public class DetalleVentaController {

    @Autowired
    private DetalleVentaService detalleVentaService;

    @GetMapping
    @Operation(summary = "Listar todos los detalles de ventas")
    public List<DetalleVenta> getAll() {
        return detalleVentaService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un detalle de venta por ID")
    public DetalleVenta findById(@PathVariable Integer id) {
        return detalleVentaService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar un nuevo detalle de venta")
    public DetalleVenta save(@RequestBody DetalleVenta detalleVenta) {
        return detalleVentaService.save(detalleVenta);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un detalle de venta por ID")
    public void delete(@PathVariable Integer id) {
        detalleVentaService.delete(id);
    }
}
