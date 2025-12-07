package com.example.tienda_virgen_del_carmen.negocio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TiendaVirgenDelCarmen {

    private String nombre;

    private List<Cliente> clientes = new ArrayList<>();
    private List<Proveedor> proveedores = new ArrayList<>();
    private List<Venta> ventas = new ArrayList<>();
    private List<CompraProveedor> comprasProveedor = new ArrayList<>();

    public TiendaVirgenDelCarmen(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // ========= CLIENTES =========

    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public Cliente buscarClientePorDocumento(String documento) {
        for (Cliente c : clientes) {
            if (c.getDocumento().equals(documento)) {
                return c;
            }
        }
        return null;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public String getResumenClientes() {
        if (clientes.isEmpty()) {
            return "No hay clientes registrados.";
        }
        StringBuilder sb = new StringBuilder();
        for (Cliente c : clientes) {
            sb.append(c.getDocumento())
                    .append(" - ")
                    .append(c.getNombre())
                    .append(" - ")
                    .append(c.getTelefono())
                    .append(" - ")
                    .append(c.getCorreo())
                    .append("\n");
        }
        return sb.toString();
    }

    // ========= PROVEEDORES =========

    public void registrarProveedor(Proveedor proveedor) {
        proveedores.add(proveedor);
    }

    public Proveedor buscarProveedorPorNit(String nit) {
        for (Proveedor p : proveedores) {
            if (p.getNit().equals(nit)) {
                return p;
            }
        }
        return null;
    }

    public List<Proveedor> getProveedores() {
        return proveedores;
    }

    public String getResumenProveedores() {
        if (proveedores.isEmpty()) {
            return "No hay proveedores registrados.";
        }
        StringBuilder sb = new StringBuilder();
        for (Proveedor p : proveedores) {
            sb.append(p.getNit())
                    .append(" - ")
                    .append(p.getNombre())
                    .append(" - ")
                    .append(p.getTelefono())
                    .append(" - ")
                    .append(p.getCorreo())
                    .append("\n");
        }
        return sb.toString();
    }

    // ========= VENTAS =========

    public void registrarVenta(Venta venta) {
        ventas.add(venta);
    }

    public double getTotalVentasHoy() {
        LocalDate hoy = LocalDate.now();
        return ventas.stream()
                .filter(v -> v.getFecha().equals(hoy))
                .mapToDouble(Venta::getTotal)
                .sum();
    }

    public double getTotalVentasMesActual() {
        LocalDate hoy = LocalDate.now();
        return ventas.stream()
                .filter(v -> v.getFecha().getYear() == hoy.getYear()
                        && v.getFecha().getMonth() == hoy.getMonth())
                .mapToDouble(Venta::getTotal)
                .sum();
    }

    // ========= COMPRAS A PROVEEDOR =========

    public void registrarCompraProveedor(CompraProveedor compra) {
        comprasProveedor.add(compra);
    }

    public double getTotalComprasMesActual() {
        LocalDate hoy = LocalDate.now();
        return comprasProveedor.stream()
                .filter(c -> c.getFecha().getYear() == hoy.getYear()
                        && c.getFecha().getMonth() == hoy.getMonth())
                .mapToDouble(CompraProveedor::getTotal)
                .sum();
    }

    // ========= GANANCIA =========

    public double getGananciaMesActual() {
        return getTotalVentasMesActual() - getTotalComprasMesActual();
    }
}
