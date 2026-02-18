package com.diegoveliz.gestionpedidos.dto;

import java.time.LocalDateTime;
import java.util.List;

public class PedidoResponse {

    private Long id;
    private String cliente;
    private LocalDateTime fecha;
    private double total;
    private List<DetalleResponse> detalles;

    public static class DetalleResponse {
        private String producto;
        private int cantidad;
        private double precioUnitario;

        public String getProducto() { return producto; }
        public void setProducto(String producto) { this.producto = producto; }

        public int getCantidad() { return cantidad; }
        public void setCantidad(int cantidad) { this.cantidad = cantidad; }

        public double getPrecioUnitario() { return precioUnitario; }
        public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public List<DetalleResponse> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleResponse> detalles) { this.detalles = detalles; }
}
