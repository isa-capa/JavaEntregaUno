package com.airtamarindo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Factura {
    private Long id;
    private Reserva reserva;
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;
    private LocalDateTime fechaEmision;

    public Factura() {}

    public Factura(Long id, Reserva reserva, BigDecimal subtotal, BigDecimal iva, BigDecimal total, LocalDateTime fechaEmision) {
        this.id = id;
        this.reserva = reserva;
        this.subtotal = subtotal;
        this.iva = iva;
        this.total = total;
        this.fechaEmision = fechaEmision;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Reserva getReserva() { return reserva; }
    public void setReserva(Reserva reserva) { this.reserva = reserva; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public BigDecimal getIva() { return iva; }
    public void setIva(BigDecimal iva) { this.iva = iva; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }

    @Override
    public String toString() {
        return "Factura{" +
            "id=" + id +
            ", reserva=" + reserva.getId() +
            ", subtotal=" + subtotal +
            ", iva=" + iva +
            ", total=" + total +
            ", fechaEmision=" + fechaEmision +
            '}';
    }
}
