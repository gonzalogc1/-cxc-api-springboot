package com.example.demo.features.categorias.controller;

import com.example.demo.core.entidades.Categoria;
import com.example.demo.features.categorias.service.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
@Tag(name = "Categorías", description = "Operaciones para la gestión de categorías")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    @Operation(summary = "Listar todas las categorías")
    public List<Categoria> getAll() {
        return categoriaService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar una categoría por ID")
    public Categoria findById(@PathVariable Integer id) {
        return categoriaService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar una nueva categoría")
    public Categoria save(@RequestBody Categoria categoria) {
        return categoriaService.save(categoria);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una categoría por ID")
    public void delete(@PathVariable Integer id) {
        categoriaService.delete(id);
    }
}
