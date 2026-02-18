package com.diegoveliz.gestionpedidos.controller;

import com.diegoveliz.gestionpedidos.dto.PedidoRequest;
import com.diegoveliz.gestionpedidos.dto.PedidoResponse;
import com.diegoveliz.gestionpedidos.service.PedidoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public PedidoResponse crearPedido(@RequestBody PedidoRequest request) {
        return pedidoService.crearPedido(request);
    }
}
