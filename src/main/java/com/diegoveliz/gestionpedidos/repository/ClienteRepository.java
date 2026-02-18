package com.diegoveliz.gestionpedidos.repository;

import com.diegoveliz.gestionpedidos.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
