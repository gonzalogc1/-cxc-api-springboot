package com.example.demo.features.gastos_operativos.service;

import com.example.demo.core.entidades.GastoOperativo;

import java.util.List;

public interface GastoOperativoService {
    List<GastoOperativo> getAll();
    GastoOperativo findById(Integer id);
    GastoOperativo save(GastoOperativo gastoOperativo);
    void delete(Integer id);
}
