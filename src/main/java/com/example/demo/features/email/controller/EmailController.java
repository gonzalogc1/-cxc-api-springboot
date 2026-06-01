package com.example.demo.features.email.controller;

import com.example.demo.features.email.dto.EmailRequestDTO;
import com.example.demo.features.email.dto.EmailResponseDTO;
import com.example.demo.features.email.service.EmailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
@Tag(name = "Email", description = "Envío de correos electrónicos vía Gmail SMTP")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/enviar")
    @Operation(summary = "Enviar un correo personalizado",
            description = "Envía un correo a cualquier dirección. Soporta texto plano y HTML.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Correo procesado",
                    content = @Content(schema = @Schema(implementation = EmailResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<EmailResponseDTO> enviar(@Valid @RequestBody EmailRequestDTO request) {
        return ResponseEntity.ok(emailService.enviar(request));
    }

    @PostMapping("/confirmacion-venta/{idVenta}")
    @Operation(summary = "Enviar confirmación de venta al cliente",
            description = "Envía un correo HTML al cliente con el resumen de su venta.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Correo de confirmación procesado"),
            @ApiResponse(responseCode = "404", description = "Venta no encontrada")
    })
    public ResponseEntity<EmailResponseDTO> confirmacionVenta(
            @Parameter(description = "ID de la venta", example = "1")
            @PathVariable Integer idVenta) {
        return ResponseEntity.ok(emailService.enviarConfirmacionVenta(idVenta));
    }

    @PostMapping("/bienvenida")
    @Operation(summary = "Enviar correo de bienvenida",
            description = "Envía un correo de bienvenida a un cliente recién registrado.")
    @ApiResponse(responseCode = "200", description = "Correo de bienvenida procesado")
    public ResponseEntity<EmailResponseDTO> bienvenida(
            @Parameter(description = "Nombre del cliente") @RequestParam String nombre,
            @Parameter(description = "Correo del cliente") @RequestParam String correo) {
        return ResponseEntity.ok(emailService.enviarBienvenida(nombre, correo));
    }
}