package com.example.demo.features.archivos.service.impl;

import com.example.demo.core.entidades.ArchivoSistema;
import com.example.demo.features.archivos.repository.ArchivoSistemaRepository;
import com.example.demo.features.archivos.service.ArchivoSistemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class ArchivoSistemaServiceImpl implements ArchivoSistemaService {

    @Autowired
    private ArchivoSistemaRepository archivoRepository;

    /**
     * Convierte el MultipartFile a bytes y lo persiste en la BD.
     */

    @Override
    public ArchivoSistema guardar(MultipartFile file, String descripcion) throws IOException {
        ArchivoSistema archivo = new ArchivoSistema();
        archivo.setNombre(file.getOriginalFilename());
        archivo.setTipo(file.getContentType());
        archivo.setDatos(file.getBytes());          // bytes del archivo
        archivo.setFechaSubida(LocalDateTime.now());
        archivo.setDescripcion(descripcion);
        return archivoRepository.save(archivo);
    }

    /**
     * Recupera el archivo completo (con sus bytes) desde la BD.
     */

    @Override
    public ArchivoSistema obtener(Integer id) {
        return archivoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Archivo no encontrado con id: " + id));
    }

    /**
     * Lista todos los archivos
     */

    @Override
    public List<ArchivoSistema> listarTodos() {
        return archivoRepository.findAll();
    }

    /**
     * Búsqueda por nombre parcial
     */

    @Override
    public List<ArchivoSistema> buscarPorNombre(String nombre) {
        return archivoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    /**
     * Elimina el registro del archivo de la BD.
     */

    @Override
    public void eliminar(Integer id) {
        archivoRepository.deleteById(id);
    }
}