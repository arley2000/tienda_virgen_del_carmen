package com.example.tienda_virgen_del_carmen.negocio;

import java.time.LocalDate;

public class CompraProveedor {

    private int id;                 // Identificador de la compra
    private Proveedor proveedor;    // A qué proveedor se le compra
    private LocalDate fecha;        // Fecha de la compra
    private double total;           // Valor total de la compra

    public CompraProveedor(int id, Proveedor proveedor, LocalDate fecha, double total) {
        this.id = id;
        this.proveedor = proveedor;
        this.fecha = fecha;
        this.total = total;
    }

    // Constructor vacío por si se necesita
    public CompraProveedor() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Compra #" + id +
                " - Proveedor: " + (proveedor != null ? proveedor.getNombre() : "N/A") +
                " - Fecha: " + fecha +
                " - Total: " + total;
    }
}
