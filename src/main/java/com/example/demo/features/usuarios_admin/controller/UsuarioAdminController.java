package com.example.demo.features.usuarios_admin.controller;

import com.example.demo.core.entidades.UsuarioAdmin;
import com.example.demo.features.usuarios_admin.service.UsuarioAdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios-admin")
@Tag(name = "Usuarios Admin", description = "Operaciones para la gestión de usuarios administradores")
public class UsuarioAdminController {

    @Autowired
    private UsuarioAdminService usuarioAdminService;

    @GetMapping
    @Operation(summary = "Listar todos los usuarios administradores")
    public List<UsuarioAdmin> getAll() {
        return usuarioAdminService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un usuario administrador por ID")
    public UsuarioAdmin findById(@PathVariable Integer id) {
        return usuarioAdminService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Guardar un nuevo usuario administrador")
    public UsuarioAdmin save(@RequestBody UsuarioAdmin usuarioAdmin) {
        return usuarioAdminService.save(usuarioAdmin);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un usuario administrador por ID")
    public void delete(@PathVariable Integer id) {
        usuarioAdminService.delete(id);
    }
}
