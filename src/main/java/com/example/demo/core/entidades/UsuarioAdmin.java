package com.example.demo.core.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios_admin")
public class UsuarioAdmin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    @NotNull
    @Size(max = 150)
    @Column(name = "nombre_completo")
    private String nombreCompleto;

    @NotNull
    @Email
    @Size(max = 100)
    @Column(unique = true)
    private String correo;

    @NotNull
    @Size(max = 255)
    @Column(name = "password_hash")
    private String passwordHash;

    @OneToMany(mappedBy = "usuarioAdmin", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Compra> compras;

    @OneToMany(mappedBy = "usuarioAdmin", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Venta> ventas;

    @OneToMany(mappedBy = "usuarioAdmin", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GastoOperativo> gastosOperativos;

    @OneToMany(mappedBy = "usuarioAdmin", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CorteCaja> cortesCaja;
}
