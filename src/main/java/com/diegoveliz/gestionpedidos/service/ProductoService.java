package com.diegoveliz.gestionpedidos.service;

import com.diegoveliz.gestionpedidos.exception.ClienteNotFoundException; // luego la cambiamos si quieres
import com.diegoveliz.gestionpedidos.model.Producto;
import com.diegoveliz.gestionpedidos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // 🔹 Obtener todos
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    // 🔹 Obtener por id
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
    }

    // 🔹 Guardar
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    // 🔹 Actualizar
    public Producto actualizar(Long id, Producto productoActualizado) {
        Producto producto = obtenerPorId(id);

        producto.setNombre(productoActualizado.getNombre());
        producto.setPrecio(productoActualizado.getPrecio());

        return productoRepository.save(producto);
    }

    // 🔹 Eliminar
    public void eliminar(Long id) {
        Producto producto = obtenerPorId(id);
        productoRepository.delete(producto);
    }
}
