package com.example.demo.features.proveedores.controller;

import com.example.demo.core.entidades.Proveedor;
import com.example.demo.features.proveedores.service.ProveedorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proveedores")
@Tag(name = "Proveedores", description = "Operaciones para la gestión de proveedores")
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;

    @GetMapping
    @Operation(summary = "Listar todos los proveedores")
    public List<Proveedor> getAll() {
        return proveedorService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un proveedor por ID")
    public Proveedor findById(@PathVariable Integer id) {
        return proveedorService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar un nuevo proveedor")
    public Proveedor save(@RequestBody Proveedor proveedor) {
        return proveedorService.save(proveedor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un proveedor por ID")
    public void delete(@PathVariable Integer id) {
        proveedorService.delete(id);
    }
}
