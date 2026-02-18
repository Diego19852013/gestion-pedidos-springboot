package com.diegoveliz.gestionpedidos.service;

import com.diegoveliz.gestionpedidos.dto.PedidoRequest;
import com.diegoveliz.gestionpedidos.dto.PedidoResponse;
import com.diegoveliz.gestionpedidos.model.*;
import com.diegoveliz.gestionpedidos.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional
    public PedidoResponse crearPedido(PedidoRequest request) {

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFecha(LocalDateTime.now());

        for (PedidoRequest.DetalleRequest detalleReq : request.getDetalles()) {

            Producto producto = productoRepository.findById(detalleReq.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (producto.getStock() < detalleReq.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - detalleReq.getCantidad());

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(producto);
            detalle.setCantidad(detalleReq.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalle.setPedido(pedido);

            pedido.getDetalles().add(detalle);
        }

        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        return convertirAPedidoResponse(pedidoGuardado);
    }

    // 🔥 ESTE MÉTODO VA FUERA
    private PedidoResponse convertirAPedidoResponse(Pedido pedido) {

        PedidoResponse response = new PedidoResponse();
        response.setId(pedido.getId());
        response.setCliente(pedido.getCliente().getNombre());
        response.setFecha(pedido.getFecha());
        response.setTotal(pedido.calcularTotal());

        List<PedidoResponse.DetalleResponse> detalles =
                pedido.getDetalles().stream().map(detalle -> {

                    PedidoResponse.DetalleResponse d =
                            new PedidoResponse.DetalleResponse();

                    d.setProducto(detalle.getProducto().getNombre());
                    d.setCantidad(detalle.getCantidad());
                    d.setPrecioUnitario(detalle.getPrecioUnitario());

                    return d;
                }).toList();

        response.setDetalles(detalles);

        return response;
    }
}
