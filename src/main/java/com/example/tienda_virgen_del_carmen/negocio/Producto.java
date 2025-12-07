package com.example.tienda_virgen_del_carmen.negocio;

public class Producto {

    private String codigo;        // Ej: P001
    private String nombre;        // Ej: Arroz 500g
    private double precioCompra;  // Lo que le cuesta a la tienda
    private double precioVenta;   // Lo que paga el cliente
    private int stockActual;      // Unidades disponibles en la tienda

    public Producto(String codigo, String nombre,
                    double precioCompra, double precioVenta,
                    int stockActual) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
    }

    // Constructor vacío por si lo necesita JavaFX o el lector de archivos
    public Producto() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(double precioCompra) {
        this.precioCompra = precioCompra;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (Stock: " + stockActual + ")";
    }
}
