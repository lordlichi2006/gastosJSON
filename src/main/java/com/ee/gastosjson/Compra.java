package com.ee.gastosjson;

public class Compra {
    private String descripcion;
    private double precio;
    private int unidades;
    private String nombre;
    private double precioTotal;

    public Compra(String descripcion, double precio, int unidades, String nombre) {
        this.descripcion = descripcion;
        this.precio = precio;
        this.unidades = unidades;
        this.nombre = nombre;
    }
    

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getUnidades() {
        return unidades;
    }

    public void setUnidades(int unidades) {
        this.unidades = unidades;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Compra [descripcion=" + descripcion + ", precio=" + precio + ", unidades=" + unidades + ", nombre="
                + nombre + "]";
    }


    public double getPrecioTotal() {
        return precioTotal;
    }


    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

}