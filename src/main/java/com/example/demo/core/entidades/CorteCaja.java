package com.example.demo.core.entidades;

import com.example.demo.core.enums.EstadoCorte;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cortes_caja")
public class CorteCaja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_corte")
    private Integer idCorte;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_admin")
    private UsuarioAdmin usuarioAdmin;

    @NotNull
    @Column(name = "fecha_apertura")
    private LocalDateTime fechaApertura = LocalDateTime.now();

    @Column(name = "fecha_cierre")
    private LocalDateTime fechaCierre;

    @NotNull
    @Column(name = "fondo_inicial", precision = 10, scale = 2)
    private BigDecimal fondoInicial;

    @NotNull
    @Column(name = "ventas_sistema", precision = 10, scale = 2)
    private BigDecimal ventasSistema = BigDecimal.ZERO;

    @NotNull
    @Column(name = "efectivo_real_cajon", precision = 10, scale = 2)
    private BigDecimal efectivoRealCajon = BigDecimal.ZERO;

    @NotNull
    @Column(precision = 10, scale = 2)
    private BigDecimal diferencia = BigDecimal.ZERO;

    @NotNull
    @Enumerated(EnumType.STRING)
    private EstadoCorte estado = EstadoCorte.ABIERTO;
}
