package com.airtamarindo;

import com.airtamarindo.model.*;
import com.airtamarindo.service.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/*** Aplicación de consola para demostrar el modelo mínimo de facturación en
aviación privada.
* Flujo:
* 1) Alta de clientes y productos.
* 2) Crear una reserva (cliente + producto + horas).
* 3) Generar factura de la reserva (IVA configurable).
*/

public class App {
    private static final CatalogoService catalogo = new CatalogoService();
    private static final FacturacionService facturacion = new FacturacionService();
    public static void main(String[] args) {
    precargarDatos();
    mostrarMenu();
    }

    private static void precargarDatos() {
    catalogo.crearCliente("Grupo Costalegre SA de CV", "GCO123456789", "ops@costalegre.mx", "+52 33 1234 5678");
    catalogo.crearCliente("Four Seasons Tamarindo", "FST987654321", "air@fstamarindo.com", "+52 312 000 1122");

    catalogo.crearProducto("AV-PVR-CHM", "Traslado privado PVR→CHM (hora devuelo Pilatus PC-12)", new BigDecimal("2800.00"), true);
    catalogo.crearProducto("AV-CHM-PVR", "Traslado privado CHM→PVR (hora devuelo Pilatus PC-12)", new BigDecimal("2800.00"), true);
    }

    private static void mostrarMenu() {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        BigDecimal tasaIva = new BigDecimal("0.16");

    while (!salir) {
        System.out.println("\n=== Facturación Aviación Privada ===");
        System.out.println("1) Listar clientes");
        System.out.println("2) Listar productos");
        System.out.println("3) Crear reserva");
        System.out.println("4) Generar factura (última reserva)");
        System.out.println("5) Ver reservas");
        System.out.println("6) Ver facturas");
        System.out.println("0) Salir");
        System.out.print("Seleccione una opción: ");

        String opcion = sc.nextLine();
        switch (opcion) {
            case "1" -> listarClientes();
            case "2" -> listarProductos();
            case "3" -> crearReserva(sc);
            case "4" -> generarFacturaUltimaReserva(tasaIva);
            case "5" -> verReservas();
            case "6" -> verFacturas();
            case "0" -> salir = true;
            default -> System.out.println("Opción no válida");
        }
    }
    sc.close();
    }

    private static void listarClientes() {
        List<Cliente> clientes = catalogo.listarClientes();
        clientes.forEach(System.out::println);
    }

    private static void listarProductos() {
        List<Producto> productos = catalogo.listarProductos();
        productos.forEach(System.out::println);
    }

    private static void crearReserva(Scanner sc) {
        System.out.print("ID de cliente: ");
        Long idCliente = Long.parseLong(sc.nextLine());
        Optional<Cliente> cliente = catalogo.buscarCliente(idCliente);
            if (cliente.isEmpty()) {
                System.out.println("Cliente no encontrado");
                return;
    }

    System.out.print("ID de producto: ");
    Long idProducto = Long.parseLong(sc.nextLine());
    Optional<Producto> producto = catalogo.buscarProducto(idProducto);
    if (producto.isEmpty()) {
        System.out.println("Producto no encontrado");
        return;
    }

    System.out.print("Horas reservadas (ej. 1.5): ");
    double horas = Double.parseDouble(sc.nextLine());
    Reserva r = facturacion.crearReserva(cliente.get(), producto.get(), horas);
        System.out.println("Reserva creada: " + r);
        System.out.println("Subtotal estimado: $" + r.calcularSubtotal());
    }

    private static void generarFacturaUltimaReserva(BigDecimal tasaIva) {
    List<Reserva> reservas = facturacion.listarReservas();
    if (reservas.isEmpty()) {
        System.out.println("No hay reservas para facturar");
        return;
    }
    Reserva ultima = reservas.get(reservas.size() - 1);
    Factura f = facturacion.generarFactura(ultima, tasaIva);
    System.out.println("Factura generada: " + f);
    }

    private static void verReservas() {
        facturacion.listarReservas().forEach(System.out::println);
    }

    private static void verFacturas() {
        facturacion.listarFacturas().forEach(System.out::println);
    }
}