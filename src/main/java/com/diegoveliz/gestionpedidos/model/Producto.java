package com.diegoveliz.gestionpedidos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.jspecify.annotations.Nullable;

@Entity
@Table(name="productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nmbre es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @Positive(message = "El precio debe ser  mayor a 0")
    @Column(nullable = false)   //no permite valores nulos NOT NULL
    private Double precio;

    @Positive(message = "El stock debe ser mayor a 0")
    @Column(nullable = false)
    private Integer stock;

    // 🔥 RELACIÓN CON DETALLE PEDIDO
    @OneToMany(mappedBy = "producto")
    private java.util.List<DetallePedido> detalles = new java.util.ArrayList<>();
}
