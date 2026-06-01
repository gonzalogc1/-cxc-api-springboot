package com.example.demo.features.email.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Respuesta tras el intento de envío de correo")
public record EmailResponseDTO(

        @Schema(description = "Indica si el correo fue enviado")
        boolean enviado,

        @Schema(description = "Dirección de destino utilizada")
        String para,

        @Schema(description = "Asunto del correo enviado")
        String asunto,

        @Schema(description = "Timestamp del envío")
        LocalDateTime enviadoEn,

        @Schema(description = "Mensaje de error en caso de fallo, null si exitoso")
        String error
) {}