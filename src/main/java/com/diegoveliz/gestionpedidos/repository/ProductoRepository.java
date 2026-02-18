package com.diegoveliz.gestionpedidos.repository;

import com.diegoveliz.gestionpedidos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
