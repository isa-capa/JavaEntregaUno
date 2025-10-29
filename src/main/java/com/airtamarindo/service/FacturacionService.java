package com.airtamarindo.service;

import com.airtamarindo.model.*;
import java.math.BigDecimal;

import java.time.LocalDateTime;
import java.util.*;

public class FacturacionService {
    private final List<Reserva> reservas = new ArrayList<>();
    private final List<Factura> facturas = new ArrayList<>();

    private long seqReserva = 1;
    private long seqFactura = 1;

    public Reserva crearReserva(Cliente cliente, Producto producto, double horas) {
        Reserva r = new Reserva(seqReserva++, cliente, producto, horas, LocalDateTime.now());
        reservas.add(r);
        return r;
        }

    public Factura generarFactura(Reserva reserva, BigDecimal tasaIva) {
        BigDecimal subtotal = reserva.calcularSubtotal();
        BigDecimal iva = subtotal.multiply(tasaIva);
        BigDecimal total = subtotal.add(iva);
        Factura f = new Factura(seqFactura++, reserva, subtotal, iva, total, LocalDateTime.now());
        facturas.add(f);
        return f;
    }

    public List<Reserva> listarReservas() { return
        Collections.unmodifiableList(reservas); }
    public List<Factura> listarFacturas() { return
        Collections.unmodifiableList(facturas); }
}
