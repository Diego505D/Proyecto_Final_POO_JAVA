package com.example.model;

/**
 * Representa un producto de la tienda.
 */
public class Producto extends ElementoInventario {
    private String nombre;
    private double precio;
    private int cantidad;
    private String categoria;

    public Producto(long id, String nombre, double precio, int cantidad, String categoria) {
        super(id);
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    // Constructor anterior para mantener compatibilidad.
    public Producto(long id, String nombre, double precio, int cantidad) {
        this(id, nombre, precio, cantidad, "Otros");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String getResumen() {
        return nombre + " | $" + String.format("%.2f", precio)
                + " | Cantidad: " + cantidad
                + " | Categoría: " + categoria;
    }
}