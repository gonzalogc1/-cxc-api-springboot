package com.example.demo.core.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "direcciones_cliente")
public class DireccionCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_direccion")
    private Integer idDireccion;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @NotNull
    @Size(max = 255)
    @Column(name = "calle_numero")
    private String calleNumero;

    @NotNull
    @Size(max = 10)
    @Column(name = "codigo_postal")
    private String codigoPostal;

    @NotNull
    @Size(max = 100)
    private String ciudad;

    @NotNull
    @Size(max = 100)
    private String estado;
}
