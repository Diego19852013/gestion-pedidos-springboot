package com.diegoveliz.gestionpedidos.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔹 RELACIÓN MUCHOS PEDIDOS -> UN CLIENTE
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    // 🔹 FECHA DEL PEDIDO
    @Column(nullable = false)
    private LocalDateTime fecha;

    // 🔹 RELACIÓN UN PEDIDO -> MUCHOS DETALLES
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetallePedido> detalles = new ArrayList<>();

    // 🔹 MÉTODO PARA CALCULAR TOTAL
    public Double calcularTotal() {
        return detalles.stream()
                .mapToDouble(d -> d.getPrecioUnitario() * d.getCantidad())
                .sum();
    }
}
