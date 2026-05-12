package com.example.demo.features.detalle_compras.controller;

import com.example.demo.core.entidades.DetalleCompra;
import com.example.demo.features.detalle_compras.service.DetalleCompraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/detalle-compras")
@Tag(name = "Detalle de Compras", description = "Operaciones para la gestión de detalles de compras")
public class DetalleCompraController {

    @Autowired
    private DetalleCompraService detalleCompraService;

    @GetMapping
    @Operation(summary = "Listar todos los detalles de compras")
    public List<DetalleCompra> getAll() {
        return detalleCompraService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un detalle de compra por ID")
    public DetalleCompra findById(@PathVariable Integer id) {
        return detalleCompraService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar un nuevo detalle de compra")
    public DetalleCompra save(@RequestBody DetalleCompra detalleCompra) {
        return detalleCompraService.save(detalleCompra);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un detalle de compra por ID")
    public void delete(@PathVariable Integer id) {
        detalleCompraService.delete(id);
    }
}
