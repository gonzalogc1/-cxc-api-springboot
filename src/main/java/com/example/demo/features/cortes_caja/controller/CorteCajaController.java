package com.example.demo.features.cortes_caja.controller;

import com.example.demo.core.entidades.CorteCaja;
import com.example.demo.features.cortes_caja.service.CorteCajaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cortes-caja")
@Tag(name = "Cortes de Caja", description = "Operaciones para la gestión de cortes de caja")
public class CorteCajaController {

    @Autowired
    private CorteCajaService corteCajaService;

    @GetMapping
    @Operation(summary = "Listar todos los cortes de caja")
    public List<CorteCaja> getAll() {
        return corteCajaService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un corte de caja por ID")
    public CorteCaja findById(@PathVariable Integer id) {
        return corteCajaService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar un nuevo corte de caja")
    public CorteCaja save(@RequestBody CorteCaja corteCaja) {
        return corteCajaService.save(corteCaja);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un corte de caja por ID")
    public void delete(@PathVariable Integer id) {
        corteCajaService.delete(id);
    }
}
