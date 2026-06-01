package com.example.demo.core.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad que representa un archivo almacenado en la base de datos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "archivos_sistema")
public class ArchivoSistema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_archivo")
    private Integer idArchivo;

    /** Nombre original del archivo  */
    @NotNull
    @Size(max = 255)
    @Column(name = "nombre")
    private String nombre;

    /** MIME type del archivo */
    @NotNull
    @Size(max = 100)
    @Column(name = "tipo")
    private String tipo;

    // Parche 
    @Column(name = "datos", nullable = false, columnDefinition = "bytea")
    private byte[] datos;

    /** Fecha y hora en que se subió el archivo */
    @Column(name = "fecha_subida")
    private LocalDateTime fechaSubida = LocalDateTime.now();

    /** Descripción opcional del archivo */
    @Size(max = 500)
    @Column(name = "descripcion")
    private String descripcion;
}