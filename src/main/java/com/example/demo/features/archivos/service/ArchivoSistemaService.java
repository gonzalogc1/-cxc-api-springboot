package com.example.demo.features.archivos.service;

import com.example.demo.core.entidades.ArchivoSistema;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ArchivoSistemaService {

    /**
     * Almacena un archivo en la base de datos.
     * @param file       archivo recibido del cliente (multipart)
     * @param descripcion descripción opcional del archivo
     * @return la entidad persistida con su ID asignado
     */

    ArchivoSistema guardar(MultipartFile file, String descripcion) throws IOException;

    /**
     * Obtiene los metadatos + bytes de un archivo por su ID.
     * @param id identificador del archivo
     * @return entidad con los datos del archivo
     */

    ArchivoSistema obtener(Integer id);

    /**
     * Lista todos los archivos almacenados (sólo metadatos, sin bytes).
     */

    List<ArchivoSistema> listarTodos();

    /**
     * Busca archivos cuyo nombre contenga el texto indicado.
     */

    List<ArchivoSistema> buscarPorNombre(String nombre);

    /**
     * Elimina un archivo de la base de datos por su ID.
     */

    void eliminar(Integer id);
}