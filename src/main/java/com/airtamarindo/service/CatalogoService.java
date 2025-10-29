package com.airtamarindo.service;

import com.airtamarindo.model.Cliente;
import com.airtamarindo.model.Producto;

import java.math.BigDecimal;
import java.util.*;

public class CatalogoService {
    private final Map<Long, Cliente> clientes = new HashMap<>();
    private final Map<Long, Producto> productos = new HashMap<>();

    private long seqCliente = 1;
    private long seqProducto = 1;

    public Cliente crearCliente(String razonSocial, String rfc, String email, String telefono) {
        Cliente c = new Cliente(seqCliente++, razonSocial, rfc, email, telefono);
        clientes.put(c.getId(), c);
        return c;
        }

    public List<Cliente> listarClientes() {
    return new ArrayList<>(clientes.values());
    }

    public Optional<Cliente> buscarCliente(Long id) {
    return Optional.ofNullable(clientes.get(id));
    }

    public Producto crearProducto(String codigo, String descripcion, BigDecimal
    precioHora, boolean activo) {
        Producto p = new Producto(seqProducto++, codigo, descripcion, precioHora, activo);
        productos.put(p.getId(), p);
        return p;
        }

    public List<Producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }

    public Optional<Producto> buscarProducto(Long id) {
        return Optional.ofNullable(productos.get(id));
    }
}
