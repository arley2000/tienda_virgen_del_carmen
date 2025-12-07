package com.example.tienda_virgen_del_carmen.negocio;

import java.time.LocalDate;

public class Venta {

    private int id;              // Identificador de la venta
    private Cliente cliente;     // Cliente al que se le vende
    private LocalDate fecha;     // Fecha de la venta
    private double total;        // Valor total de la venta

    public Venta(int id, Cliente cliente, LocalDate fecha, double total) {
        this.id = id;
        this.cliente = cliente;
        this.fecha = fecha;
        this.total = total;
    }

    // Constructor vacío por si se necesita
    public Venta() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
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
        return "Venta #" + id +
                " - Cliente: " + (cliente != null ? cliente.getNombre() : "N/A") +
                " - Fecha: " + fecha +
                " - Total: " + total;
    }
}
