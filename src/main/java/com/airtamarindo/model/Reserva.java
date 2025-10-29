package com.airtamarindo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Reserva {
    private Long id;
    private Cliente cliente;
    private Producto producto;
    private double horas;
    private LocalDateTime fechaReserva;

    public Reserva() {}

    public Reserva(Long id, Cliente cliente, Producto producto, double horas, LocalDateTime fechaReserva) {
        this.id = id;
        this.cliente = cliente;
        this.producto = producto;
        this.horas = horas;
        this.fechaReserva = fechaReserva;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public double getHoras() { return horas; }
    public void setHoras(double horas) { this.horas = horas; }

    public LocalDateTime getFechaReserva() { return fechaReserva; }
    public void setFechaReserva(LocalDateTime fechaReserva) { this.fechaReserva = fechaReserva; }

    public BigDecimal calcularSubtotal() {
    return producto.getPrecioHora().multiply(BigDecimal.valueOf(horas));
    }

    @Override
    public String toString() {
        return "Reserva{" +
            "id=" + id +
            ", cliente=" + cliente.getRazonSocial() +
            ", producto=" + producto.getCodigo() +
            ", horas=" + horas +
            ", fechaReserva=" + fechaReserva +
            '}';
    }
}