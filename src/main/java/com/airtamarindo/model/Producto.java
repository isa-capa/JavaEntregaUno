package com.airtamarindo.model;

import java.math.BigDecimal;

public class Producto {
    private Long id;
    private String codigo;
    private String descripcion;
    private BigDecimal precioHora;
    private boolean activo;

    public Producto() {}

    public Producto(Long id, String codigo, String descripcion, BigDecimal
    precioHora, boolean activo) {
    this.id = id;
    this.codigo = codigo;
    this.descripcion = descripcion;
    this.precioHora = precioHora;
    this.activo = activo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public BigDecimal getPrecioHora() { return precioHora; }
    public void setPrecioHora(BigDecimal precioHora) { this.precioHora = precioHora; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    
    @Override
    public String toString() {
        return "Producto{" +
        "id=" + id +
        ", codigo='" + codigo + '\'' +
        ", descripcion='" + descripcion + '\'' +
        ", precioHora=" + precioHora +
        ", activo=" + activo +
        '}';
    }
}
