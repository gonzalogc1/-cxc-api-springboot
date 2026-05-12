package com.example.demo.features.gastos_operativos.controller;

import com.example.demo.core.entidades.GastoOperativo;
import com.example.demo.features.gastos_operativos.service.GastoOperativoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gastos-operativos")
@Tag(name = "Gastos Operativos", description = "Operaciones para la gestión de gastos operativos")
public class GastoOperativoController {

    @Autowired
    private GastoOperativoService gastoOperativoService;

    @GetMapping
    @Operation(summary = "Listar todos los gastos operativos")
    public List<GastoOperativo> getAll() {
        return gastoOperativoService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un gasto operativo por ID")
    public GastoOperativo findById(@PathVariable Integer id) {
        return gastoOperativoService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar un nuevo gasto operativo")
    public GastoOperativo save(@RequestBody GastoOperativo gastoOperativo) {
        return gastoOperativoService.save(gastoOperativo);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un gasto operativo por ID")
    public void delete(@PathVariable Integer id) {
        gastoOperativoService.delete(id);
    }
}
