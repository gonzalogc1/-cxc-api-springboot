package com.example.demo.features.detalle_compras.service.impl;

import com.example.demo.core.entidades.DetalleCompra;
import com.example.demo.features.detalle_compras.repository.DetalleCompraRepository;
import com.example.demo.features.detalle_compras.service.DetalleCompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleCompraServiceImpl implements DetalleCompraService {

    @Autowired
    private DetalleCompraRepository detalleCompraRepository;

    @Override
    public List<DetalleCompra> getAll() {
        return detalleCompraRepository.findAll();
    }

    @Override
    public DetalleCompra findById(Integer id) {
        return detalleCompraRepository.findById(id).orElse(null);
    }

    @Override
    public DetalleCompra save(DetalleCompra detalleCompra) {
        return detalleCompraRepository.save(detalleCompra);
    }

    @Override
    public void delete(Integer id) {
        detalleCompraRepository.deleteById(id);
    }
}
