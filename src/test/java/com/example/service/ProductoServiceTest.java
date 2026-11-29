package com.example.service;

import com.example.model.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductoServiceTest {

    @Test
    void permiteRegistrarConsultarActualizarYEliminar() {
        ProductoService servicio = new ProductoService();

        Producto producto = servicio.registrar("Arroz", 3500, 10);
        assertEquals(1, servicio.listar().size());
        assertEquals("Arroz", servicio.buscarPorId(producto.getId()).orElseThrow().getNombre());

        assertTrue(servicio.actualizar(producto.getId(), "Arroz premium", 4200, 8));
        assertEquals("Arroz premium", servicio.buscarPorId(producto.getId()).orElseThrow().getNombre());

        assertTrue(servicio.eliminar(producto.getId()));
        assertTrue(servicio.listar().isEmpty());
    }
}
