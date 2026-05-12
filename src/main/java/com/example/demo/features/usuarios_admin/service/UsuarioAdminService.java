package com.example.demo.features.usuarios_admin.service;

import com.example.demo.core.entidades.UsuarioAdmin;

import java.util.List;

public interface UsuarioAdminService {
    List<UsuarioAdmin> getAll();
    UsuarioAdmin findById(Integer id);
    UsuarioAdmin save(UsuarioAdmin usuarioAdmin);
    void delete(Integer id);
}
