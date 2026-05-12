package com.example.demo.features.productos.controller;

import com.example.demo.core.entidades.Producto;
import com.example.demo.features.productos.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@Tag(name = "Productos", description = "Operaciones para la gestión de productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    @Operation(summary = "Listar todos los productos")
    public List<Producto> getAll() {
        return productoService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un producto por ID")
    public Producto findById(@PathVariable Integer id) {
        return productoService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar un nuevo producto")
    public Producto save(@RequestBody Producto producto) {
        return productoService.save(producto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un producto por ID")
    public void delete(@PathVariable Integer id) {
        productoService.delete(id);
    }
}
