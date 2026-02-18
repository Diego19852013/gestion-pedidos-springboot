package com.diegoveliz.gestionpedidos.repository;

import com.diegoveliz.gestionpedidos.model.Pedido;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}

