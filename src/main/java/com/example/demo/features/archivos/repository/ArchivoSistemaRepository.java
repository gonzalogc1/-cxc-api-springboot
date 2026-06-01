package com.example.demo.features.archivos.repository;

import com.example.demo.core.entidades.ArchivoSistema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para la gestión de archivos del sistema.
 */
@Repository
public interface ArchivoSistemaRepository extends JpaRepository<ArchivoSistema, Integer> {

    /** Busca archivos por nombre  */
    List<ArchivoSistema> findByNombreContainingIgnoreCase(String nombre);

    /** Busca archivos por tipo MIME */
    List<ArchivoSistema> findByTipo(String tipo);
}