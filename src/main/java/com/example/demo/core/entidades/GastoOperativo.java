package com.example.demo.core.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "gastos_operativos")
public class GastoOperativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_gasto")
    private Integer idGasto;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_admin")
    private UsuarioAdmin usuarioAdmin;

    @NotNull
    @Column(name = "fecha_gasto")
    private LocalDate fechaGasto;

    @NotNull
    @Size(max = 50)
    @Column(name = "categoria_gasto")
    private String categoriaGasto;

    @NotNull
    @Size(max = 255)
    private String concepto;

    @NotNull
    @Column(precision = 10, scale = 2)
    private BigDecimal monto;
}
