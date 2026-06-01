package com.example.demo.features.email.service.impl;

import com.example.demo.core.entidades.Venta;
import com.example.demo.features.email.dto.EmailRequestDTO;
import com.example.demo.features.email.dto.EmailResponseDTO;
import com.example.demo.features.email.service.EmailService;
import com.example.demo.features.ventas.repository.VentaRepository;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private VentaRepository ventaRepository;

    @Value("${spring.mail.username}")
    private String remitente;

    @Override
    public EmailResponseDTO enviar(EmailRequestDTO request) {
        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");

            helper.setFrom(remitente);
            helper.setTo(request.para());
            helper.setSubject(request.asunto());
            helper.setText(request.cuerpo(), request.esHtml());

            mailSender.send(mensaje);

            return new EmailResponseDTO(true, request.para(), request.asunto(),
                    LocalDateTime.now(), null);

        } catch (Exception e) {
            return new EmailResponseDTO(false, request.para(), request.asunto(),
                    LocalDateTime.now(), e.getMessage());
        }
    }

    @Override
    public EmailResponseDTO enviarConfirmacionVenta(Integer idVenta) {
        Venta venta = ventaRepository.findById(idVenta)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada: " + idVenta));

        String correo = venta.getCliente().getCorreo();
        String nombre = venta.getCliente().getNombreCompleto();
        String asunto = "CXC Store — Confirmación de pedido #" + idVenta;
        String cuerpo = """
                <h2>¡Gracias por tu compra, %s!</h2>
                <p>Tu pedido <strong>#%d</strong> ha sido registrado exitosamente.</p>
                <p><strong>Total:</strong> $%s</p>
                <p><strong>Estado:</strong> %s</p>
                <p>Nos pondremos en contacto contigo cuando tu pedido esté en camino.</p>
                <br><p>— Equipo CXC Store</p>
                """.formatted(nombre, idVenta, venta.getTotal(), venta.getEstadoPedido());

        return enviar(new EmailRequestDTO(correo, asunto, cuerpo, true));
    }

    @Override
    public EmailResponseDTO enviarBienvenida(String nombreCliente, String correoCliente) {
        String asunto = "¡Bienvenido a CXC Store, " + nombreCliente + "!";
        String cuerpo = """
                <h2>Hola, %s 👋</h2>
                <p>Tu cuenta en <strong>CXC Store</strong> ha sido creada exitosamente.</p>
                <p>Ya puedes iniciar sesión y comenzar a explorar nuestro catálogo.</p>
                <br><p>— Equipo CXC Store</p>
                """.formatted(nombreCliente);

        return enviar(new EmailRequestDTO(correoCliente, asunto, cuerpo, true));
    }
}