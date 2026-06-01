package com.example.demo.features.archivos.controller;

import com.example.demo.core.entidades.ArchivoSistema;
import com.example.demo.features.archivos.dto.ArchivoMetadataDTO;
import com.example.demo.features.archivos.service.ArchivoSistemaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@RestController
@RequestMapping("/archivos")
@Tag(name = "Archivos del Sistema",
        description = "Carga (upload), descarga (download) y gestión de archivos almacenados en la BD")
public class ArchivoSistemaController {

    @Autowired
    private ArchivoSistemaService archivoService;

    // -------------------------------------------------------------------------
    // POST /archivos/upload  — Subir un archivo
    // -------------------------------------------------------------------------
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Subir un archivo al sistema",
            description = "Recibe un archivo multipart y lo almacena en la base de datos (PostgreSQL/Supabase). "
                    + "Acepta cualquier tipo de archivo. Tamaño máximo: 10 MB."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Archivo guardado exitosamente",
                    content = @Content(schema = @Schema(implementation = ArchivoMetadataDTO.class))),
            @ApiResponse(responseCode = "400", description = "Archivo vacío o parámetros inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno al procesar el archivo")
    })
    public ResponseEntity<ArchivoMetadataDTO> upload(
            @Parameter(description = "Archivo a subir (multipart/form-data)", required = true)
            @RequestParam("file") MultipartFile file,

            @Parameter(description = "Descripción opcional del archivo (ej. 'Factura mayo 2026')")
            @RequestParam(value = "descripcion", required = false) String descripcion
    ) throws IOException {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        ArchivoSistema guardado = archivoService.guardar(file, descripcion);

        ArchivoMetadataDTO dto = new ArchivoMetadataDTO(
                guardado.getIdArchivo(),
                guardado.getNombre(),
                guardado.getTipo(),
                guardado.getDescripcion(),
                guardado.getFechaSubida(),
                "/archivos/" + guardado.getIdArchivo() + "/download"
        );

        return ResponseEntity.ok(dto);
    }

    // -------------------------------------------------------------------------
    // GET /archivos  — Listar metadatos de todos los archivos
    // -------------------------------------------------------------------------
    @GetMapping
    @Operation(
            summary = "Listar todos los archivos del sistema",
            description = "Retorna los metadatos de todos los archivos almacenados. "

    )
    @ApiResponse(responseCode = "200", description = "Lista de metadatos de archivos")
    public ResponseEntity<List<ArchivoMetadataDTO>> listarTodos() {
        List<ArchivoMetadataDTO> lista = archivoService.listarTodos().stream()
                .map(a -> new ArchivoMetadataDTO(
                        a.getIdArchivo(),
                        a.getNombre(),
                        a.getTipo(),
                        a.getDescripcion(),
                        a.getFechaSubida(),
                        "/archivos/" + a.getIdArchivo() + "/download"))
                .toList();
        return ResponseEntity.ok(lista);
    }

    // -------------------------------------------------------------------------
    // GET /archivos/{id}/download  — Descargar un archivo
    // -------------------------------------------------------------------------
    @GetMapping("/{id}/download")
    @Operation(
            summary = "Descargar un archivo por su ID",
            description = "Recupera el archivo binario almacenado en la BD y lo devuelve con "
                    + "los headers correctos para que el navegador lo descargue o muestre."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Archivo descargado exitosamente",
                    content = @Content(mediaType = "application/octet-stream")),
            @ApiResponse(responseCode = "404", description = "Archivo no encontrado con el ID indicado")
    })
    public ResponseEntity<byte[]> download(
            @Parameter(description = "ID del archivo a descargar", required = true)
            @PathVariable Integer id
    ) {
        try {
            ArchivoSistema archivo = archivoService.obtener(id);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + archivo.getNombre() + "\"")
                    .contentType(MediaType.parseMediaType(archivo.getTipo()))
                    .body(archivo.getDatos());
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // -------------------------------------------------------------------------
    // GET /archivos/buscar?nombre=  — Buscar por nombre
    // -------------------------------------------------------------------------
    @GetMapping("/buscar")
    @Operation(
            summary = "Buscar archivos por nombre",
            description = "Filtra archivos cuyo nombre contenga el texto indicado."
    )
    @ApiResponse(responseCode = "200", description = "Resultados de la búsqueda")
    public ResponseEntity<List<ArchivoMetadataDTO>> buscar(
            @Parameter(description = "Texto a buscar en el nombre del archivo", example = "factura")
            @RequestParam String nombre
    ) {
        List<ArchivoMetadataDTO> resultado = archivoService.buscarPorNombre(nombre).stream()
                .map(a -> new ArchivoMetadataDTO(
                        a.getIdArchivo(),
                        a.getNombre(),
                        a.getTipo(),
                        a.getDescripcion(),
                        a.getFechaSubida(),
                        "/archivos/" + a.getIdArchivo() + "/download"))
                .toList();
        return ResponseEntity.ok(resultado);
    }

    // -------------------------------------------------------------------------
    // DELETE /archivos/{id}  — Eliminar un archivo
    // -------------------------------------------------------------------------
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Eliminar un archivo por su ID",
            description = "Borra permanentemente el registro del archivo de la base de datos."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Archivo eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Archivo no encontrado")
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del archivo a eliminar", required = true)
            @PathVariable Integer id
    ) {
        try {
            archivoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}