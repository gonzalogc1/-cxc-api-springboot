package com.example.demo.features.cortes_caja.service.impl;

import com.example.demo.core.entidades.CorteCaja;
import com.example.demo.features.cortes_caja.repository.CorteCajaRepository;
import com.example.demo.features.cortes_caja.service.CorteCajaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CorteCajaServiceImpl implements CorteCajaService {

    @Autowired
    private CorteCajaRepository corteCajaRepository;

    @Override
    public List<CorteCaja> getAll() {
        return corteCajaRepository.findAll();
    }

    @Override
    public CorteCaja findById(Integer id) {
        return corteCajaRepository.findById(id).orElse(null);
    }

    @Override
    public CorteCaja save(CorteCaja corteCaja) {
        return corteCajaRepository.save(corteCaja);
    }

    @Override
    public void delete(Integer id) {
        corteCajaRepository.deleteById(id);
    }
}
