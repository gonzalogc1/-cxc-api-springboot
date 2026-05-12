package com.example.demo.features.categorias.service;

import com.example.demo.core.entidades.Categoria;

import java.util.List;

public interface CategoriaService {
    List<Categoria> getAll();
    Categoria findById(Integer id);
    Categoria save(Categoria categoria);
    void delete(Integer id);
}
