package com.example.model;

/**
 * Clase base para los elementos que se pueden administrar en el inventario.
 * Es abstracta porque representa una idea general y no se instancia directamente.
 */
public abstract class ElementoInventario {
    private final long id;

    public ElementoInventario(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    // Cada elemento concreto define cómo se muestra su resumen.
    public abstract String getResumen();
}