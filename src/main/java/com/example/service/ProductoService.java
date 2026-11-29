package com.example.service;

import com.example.model.Producto;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Implementación de las operaciones CRUD.
 * Los datos se guardan en memoria usando un ArrayList.
 */
@Service
public class ProductoService implements ProductoOperaciones {

    private final List<Producto> productos = new ArrayList<>();
    private long siguienteId = 1;

    @Override
    public Producto registrar(String nombre, double precio, int cantidad, String categoria) {
        Producto producto = new Producto(
                siguienteId++, nombre, precio, cantidad, categoria
        );

        productos.add(producto);
        return producto;
    }

    @Override
    public List<Producto> listar() {
        return new ArrayList<>(productos);
    }

    @Override
    public Optional<Producto> buscarPorId(long id) {
        return productos.stream()
                .filter(producto -> producto.getId() == id)
                .findFirst();
    }

    @Override
    public boolean actualizar(
            long id, String nombre, double precio, int cantidad, String categoria) {

        Optional<Producto> encontrado = buscarPorId(id);

        if (encontrado.isEmpty()) {
            return false;
        }

        Producto producto = encontrado.get();
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setCantidad(cantidad);
        producto.setCategoria(categoria);

        return true;
    }

    @Override
    public boolean eliminar(long id) {
        return productos.removeIf(producto -> producto.getId() == id);
    }
}