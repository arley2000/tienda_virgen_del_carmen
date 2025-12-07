package com.example.tienda_virgen_del_carmen.negocio;

public class Proveedor {

    private String nit;       // Identificación del proveedor
    private String nombre;    // Nombre del proveedor
    private String telefono;
    private String correo;

    public Proveedor(String nit, String nombre, String telefono, String correo) {
        this.nit = nit;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Constructor vacío por si se necesita
    public Proveedor() {
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return nit + " - " + nombre;
    }
}

