package com.example.demo.features.direcciones_cliente.controller;

import com.example.demo.core.entidades.DireccionCliente;
import com.example.demo.features.direcciones_cliente.service.DireccionClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/direcciones-cliente")
@Tag(name = "Direcciones de Cliente", description = "Operaciones para la gestión de direcciones de clientes")
public class DireccionClienteController {

    @Autowired
    private DireccionClienteService direccionClienteService;

    @GetMapping
    @Operation(summary = "Listar todas las direcciones de clientes")
    public List<DireccionCliente> getAll() {
        return direccionClienteService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar una dirección de cliente por ID")
    public DireccionCliente findById(@PathVariable Integer id) {
        return direccionClienteService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar una nueva dirección de cliente")
    public DireccionCliente save(@RequestBody DireccionCliente direccionCliente) {
        return direccionClienteService.save(direccionCliente);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una dirección de cliente por ID")
    public void delete(@PathVariable Integer id) {
        direccionClienteService.delete(id);
    }
}
