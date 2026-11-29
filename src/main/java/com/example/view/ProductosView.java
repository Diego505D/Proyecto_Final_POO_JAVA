package com.example.view;

import com.example.model.ElementoInventario;
import com.example.model.Producto;
import com.example.service.ProductoOperaciones;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class ProductosView extends VerticalLayout {

    private final ProductoOperaciones servicio;

    private final TextField nombre = new TextField("Nombre");
    private final NumberField precio = new NumberField("Precio");
    private final NumberField cantidad = new NumberField("Cantidad");

    // ComboBox para seleccionar la categoría del producto.
    private final ComboBox<String> categoria = new ComboBox<>("Categoría");

    private final Button guardarButton = new Button("Registrar producto");
    private final Button limpiarButton = new Button("Limpiar");

    private final Grid<Producto> grid = new Grid<>(Producto.class, false);

    private Long productoEnEdicionId;

    public ProductosView(ProductoOperaciones servicio) {
        this.servicio = servicio;

        configurarFormulario();
        configurarTabla();

        add(new H2("Gestor de Productos"));
        add(new H2("Datos del producto"));
        add(new HorizontalLayout(nombre, precio, cantidad));
        add(new HorizontalLayout(categoria));
        add(new HorizontalLayout(guardarButton, limpiarButton));
        add(new H2("Productos registrados"));
        add(grid);

        setSpacing(true);
        setPadding(true);
        setSizeFull();

        grid.setWidthFull();
        grid.setHeight("380px");

        actualizarTabla();
    }

    private void configurarFormulario() {
        nombre.setRequired(true);
        nombre.setRequiredIndicatorVisible(true);
        nombre.setPlaceholder("Ej. Arroz");

        precio.setRequired(true);
        precio.setRequiredIndicatorVisible(true);
        precio.setMin(0.01);
        precio.setStep(0.01);
        precio.setPlaceholder("Ej. 3500");

        cantidad.setRequired(true);
        cantidad.setRequiredIndicatorVisible(true);
        cantidad.setMin(0);
        cantidad.setStep(1);
        cantidad.setPlaceholder("Ej. 10");

        // Opciones disponibles en el ComboBox.
        categoria.setItems("Alimentos", "Aseo", "Tecnología", "Otros");
        categoria.setPlaceholder("Selecciona una categoría");
        categoria.setRequired(true);
        categoria.setRequiredIndicatorVisible(true);

        guardarButton.addClickListener(event -> guardarProducto());
        limpiarButton.addClickListener(event -> limpiarFormulario());
    }

    private void configurarTabla() {
        grid.addColumn(Producto::getId)
                .setHeader("ID")
                .setAutoWidth(true);

        grid.addColumn(Producto::getNombre)
                .setHeader("Nombre")
                .setAutoWidth(true);

        grid.addColumn(producto -> String.format("$ %.2f", producto.getPrecio()))
                .setHeader("Precio")
                .setAutoWidth(true);

        grid.addColumn(Producto::getCantidad)
                .setHeader("Cantidad")
                .setAutoWidth(true);

        grid.addColumn(Producto::getCategoria)
                .setHeader("Categoría")
                .setAutoWidth(true);

        grid.addComponentColumn(producto -> {
            Button editar = new Button("Editar", event -> cargarProducto(producto));
            Button eliminar = new Button("Eliminar", event -> confirmarEliminacion(producto));

            return new HorizontalLayout(editar, eliminar);
        }).setHeader("Acciones").setAutoWidth(true);
    }

    // CREATE y UPDATE: registrar un producto o guardar sus cambios.
    private void guardarProducto() {
        String nombreProducto = nombre.getValue() == null
                ? "" : nombre.getValue().trim();

        Double precioProducto = precio.getValue();
        Double cantidadProducto = cantidad.getValue();
        String categoriaProducto = categoria.getValue();

        if (nombreProducto.isEmpty()
                || precioProducto == null
                || cantidadProducto == null
                || categoriaProducto == null
                || categoriaProducto.isBlank()) {

            Notification.show("Completa todos los campos.");
            return;
        }

        if (!Double.isFinite(precioProducto)
                || !Double.isFinite(cantidadProducto)
                || precioProducto <= 0
                || cantidadProducto < 0
                || cantidadProducto % 1 != 0
                || cantidadProducto > Integer.MAX_VALUE) {

            Notification.show("Revisa el precio y la cantidad ingresados.");
            return;
        }

        int cantidadEntera = cantidadProducto.intValue();

        if (productoEnEdicionId == null) {

            Producto nuevo = servicio.registrar(
                    nombreProducto,
                    precioProducto,
                    cantidadEntera,
                    categoriaProducto
            );

            mostrarResumen(nuevo);
            Notification.show("Producto registrado correctamente.");

        } else {

            boolean actualizado = servicio.actualizar(
                    productoEnEdicionId,
                    nombreProducto,
                    precioProducto,
                    cantidadEntera,
                    categoriaProducto
            );

            if (actualizado) {
                Notification.show("Producto actualizado correctamente.");
            } else {
                Notification.show("No se encontró el producto.");
            }
        }

        actualizarTabla();
        limpiarFormulario();
    }

    // READ: obtiene los productos del servicio y los muestra en el Grid.
    private void actualizarTabla() {
        grid.setItems(servicio.listar());
    }

    // Carga los datos del producto seleccionado para editarlo.
    private void cargarProducto(Producto producto) {
        productoEnEdicionId = producto.getId();

        nombre.setValue(producto.getNombre());
        precio.setValue(producto.getPrecio());
        cantidad.setValue((double) producto.getCantidad());
        categoria.setValue(producto.getCategoria());

        guardarButton.setText("Guardar cambios");

        Notification.show("Editando el producto: " + producto.getNombre());
    }

    // DELETE: solicita confirmación antes de eliminar.
    private void confirmarEliminacion(Producto producto) {
        Dialog dialogo = new Dialog();

        dialogo.setHeaderTitle("Eliminar producto");
        dialogo.add(new Paragraph(
                "¿Seguro que deseas eliminar " + producto.getNombre() + "?"
        ));

        Button cancelar = new Button("Cancelar", event -> dialogo.close());

        Button confirmar = new Button("Eliminar", event -> {
            if (servicio.eliminar(producto.getId())) {

                Notification.show("Producto eliminado correctamente.");
                actualizarTabla();

                if (productoEnEdicionId != null
                        && productoEnEdicionId.longValue() == producto.getId()) {
                    limpiarFormulario();
                }

            } else {
                Notification.show("No se encontró el producto.");
            }

            dialogo.close();
        });

        dialogo.getFooter().add(cancelar, confirmar);
        dialogo.open();
    }

    // Limpia todos los campos y restablece el formulario.
    private void limpiarFormulario() {
        nombre.clear();
        precio.clear();
        cantidad.clear();
        categoria.clear();

        productoEnEdicionId = null;
        guardarButton.setText("Registrar producto");
    }

    // Polimorfismo: recibe la clase abstracta, pero se le pasa un Producto.
    private void mostrarResumen(ElementoInventario elemento) {
        Notification.show("Registrado: " + elemento.getResumen());
    }
}