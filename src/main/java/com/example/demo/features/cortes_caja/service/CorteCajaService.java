package com.example.demo.features.cortes_caja.service;

import com.example.demo.core.entidades.CorteCaja;

import java.util.List;

public interface CorteCajaService {
    List<CorteCaja> getAll();
    CorteCaja findById(Integer id);
    CorteCaja save(CorteCaja corteCaja);
    void delete(Integer id);
}
