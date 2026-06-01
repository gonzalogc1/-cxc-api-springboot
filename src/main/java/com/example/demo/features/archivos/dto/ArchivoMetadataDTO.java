package com.example.demo.features.archivos.dto;

import java.time.LocalDateTime;

/**
 * DTO de metadatos de archivo — se usa en el endpoint GET /archivos
 * para evitar cargar los bytes en la respuesta de listado.
 */
public record ArchivoMetadataDTO(
        Integer idArchivo,
        String nombre,
        String tipo,
        String descripcion,
        LocalDateTime fechaSubida,
        String urlDescarga    
) {}