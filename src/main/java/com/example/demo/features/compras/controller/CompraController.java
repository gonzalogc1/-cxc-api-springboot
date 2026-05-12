package com.example.demo.features.compras.controller;

import com.example.demo.core.entidades.Compra;
import com.example.demo.features.compras.service.CompraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compras")
@Tag(name = "Compras", description = "Operaciones para la gestión de compras")
public class CompraController {

    @Autowired
    private CompraService compraService;

    @GetMapping
    @Operation(summary = "Listar todas las compras")
    public List<Compra> getAll() {
        return compraService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar una compra por ID")
    public Compra findById(@PathVariable Integer id) {
        return compraService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar una nueva compra")
    public Compra save(@RequestBody Compra compra) {
        return compraService.save(compra);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una compra por ID")
    public void delete(@PathVariable Integer id) {
        compraService.delete(id);
    }
}
