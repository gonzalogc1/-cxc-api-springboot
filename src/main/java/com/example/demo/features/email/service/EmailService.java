package com.example.demo.features.email.service;

import com.example.demo.features.email.dto.EmailRequestDTO;
import com.example.demo.features.email.dto.EmailResponseDTO;

public interface EmailService {

    EmailResponseDTO enviar(EmailRequestDTO request);
    EmailResponseDTO enviarConfirmacionVenta(Integer idVenta);
    EmailResponseDTO enviarBienvenida(String nombreCliente, String correoCliente);
}