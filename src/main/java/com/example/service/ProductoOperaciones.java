package com.example.service;

import com.example.model.Producto;
import java.util.List;
import java.util.Optional;

/**
 * Define las operaciones que debe ofrecer el servicio de productos.
 */
public interface ProductoOperaciones {

    Producto registrar(String nombre, double precio, int cantidad, String categoria);

    List<Producto> listar();

    Optional<Producto> buscarPorId(long id);

    boolean actualizar(long id, String nombre, double precio, int cantidad, String categoria);

    boolean eliminar(long id);

    // Métodos anteriores para mantener compatibilidad.
    default Producto registrar(String nombre, double precio, int cantidad) {
        return registrar(nombre, precio, cantidad, "Otros");
    }

    default boolean actualizar(long id, String nombre, double precio, int cantidad) {
        return actualizar(id, nombre, precio, cantidad, "Otros");
    }
}