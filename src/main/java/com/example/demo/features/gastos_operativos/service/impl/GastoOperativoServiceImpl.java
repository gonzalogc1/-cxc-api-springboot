package com.example.demo.features.gastos_operativos.service.impl;

import com.example.demo.core.entidades.GastoOperativo;
import com.example.demo.features.gastos_operativos.repository.GastoOperativoRepository;
import com.example.demo.features.gastos_operativos.service.GastoOperativoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GastoOperativoServiceImpl implements GastoOperativoService {

    @Autowired
    private GastoOperativoRepository gastoOperativoRepository;

    @Override
    public List<GastoOperativo> getAll() {
        return gastoOperativoRepository.findAll();
    }

    @Override
    public GastoOperativo findById(Integer id) {
        return gastoOperativoRepository.findById(id).orElse(null);
    }

    @Override
    public GastoOperativo save(GastoOperativo gastoOperativo) {
        return gastoOperativoRepository.save(gastoOperativo);
    }

    @Override
    public void delete(Integer id) {
        gastoOperativoRepository.deleteById(id);
    }
}
