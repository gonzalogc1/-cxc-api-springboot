package com.example.demo.features.email.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Datos para enviar un correo electrónico")
public record EmailRequestDTO(

        @Schema(description = "Dirección de destino", example = "cliente@gmail.com")
        @NotBlank @Email
        String para,

        @Schema(description = "Asunto del correo", example = "Confirmación de pedido #1042")
        @NotBlank
        String asunto,

        @Schema(description = "Cuerpo del mensaje (texto plano o HTML)", example = "<h1>Gracias por tu compra</h1>")
        @NotNull
        String cuerpo,

        @Schema(description = "¿Enviar cuerpo como HTML?", example = "true")
        boolean esHtml
) {}