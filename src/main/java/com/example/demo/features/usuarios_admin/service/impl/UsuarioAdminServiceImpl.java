package com.example.demo.features.usuarios_admin.service.impl;

import com.example.demo.core.entidades.UsuarioAdmin;
import com.example.demo.features.usuarios_admin.repository.UsuarioAdminRepository;
import com.example.demo.features.usuarios_admin.service.UsuarioAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioAdminServiceImpl implements UsuarioAdminService {

    @Autowired
    private UsuarioAdminRepository usuarioAdminRepository;

    @Override
    public List<UsuarioAdmin> getAll() {
        return usuarioAdminRepository.findAll();
    }

    @Override
    public UsuarioAdmin findById(Integer id) {
        return usuarioAdminRepository.findById(id).orElse(null);
    }

    @Override
    public UsuarioAdmin save(UsuarioAdmin usuarioAdmin) {
        return usuarioAdminRepository.save(usuarioAdmin);
    }

    @Override
    public void delete(Integer id) {
        usuarioAdminRepository.deleteById(id);
    }
}
