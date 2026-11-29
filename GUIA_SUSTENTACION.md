# Guía rápida para sustentar — Gestor de Productos

## Cómo está organizado

La aplicación tiene una sola pantalla: `src/main/java/com/example/view/ProductosView.java`.
Spring crea el servicio `ProductoService` y se lo entrega a la vista mediante el constructor. La vista no administra directamente el `ArrayList`: le pide las operaciones al servicio a través de la interfaz `ProductoOperaciones`.

## Dónde está cada operación CRUD

| Operación | Archivo | Método | Qué hace |
|---|---|---|---|
| Registrar (Create) | `view/ProductosView.java` | `guardarProducto()` | Valida los campos y, si no se está editando, llama a `servicio.registrar(...)`. |
| Guardar en memoria | `service/ProductoService.java` | `registrar(...)` | Crea el objeto `Producto`, le asigna un ID y lo agrega al `ArrayList`. |
| Consultar (Read) | `view/ProductosView.java` | `actualizarTabla()` | Pide la lista al servicio y la carga en el `Grid`. |
| Entregar la lista | `service/ProductoService.java` | `listar()` | Devuelve una copia de la lista de productos. |
| Buscar por ID | `service/ProductoService.java` | `buscarPorId(...)` | Busca un producto por su identificador. |
| Preparar edición | `view/ProductosView.java` | `cargarProducto(...)` | Pasa los datos de la fila seleccionada al formulario. |
| Modificar (Update) | `view/ProductosView.java` | `guardarProducto()` | Cuando hay un ID en edición, llama a `servicio.actualizar(...)`. |
| Aplicar modificación | `service/ProductoService.java` | `actualizar(...)` | Busca el objeto y cambia nombre, precio y cantidad. |
| Eliminar (Delete) | `view/ProductosView.java` | `confirmarEliminacion(...)` | Abre un diálogo y, al confirmar, llama a `servicio.eliminar(...)`. |
| Aplicar eliminación | `service/ProductoService.java` | `eliminar(...)` | Quita del `ArrayList` el producto cuyo ID coincide. |

## POO: dónde señalar en el código

- **Clases y objetos:** la clase está en `model/Producto.java`; cada registro que se crea con `new Producto(...)` es un objeto.
- **Encapsulamiento:** en `Producto.java`, `nombre`, `precio` y `cantidad` son `private`. Se consultan con getters y se cambian con setters.
- **Constructor:** `Producto(long id, String nombre, double precio, int cantidad)` inicializa el producto y llama a `super(id)`.
- **Herencia:** `Producto extends ElementoInventario`, en `model/Producto.java`.
- **Clase abstracta:** `model/ElementoInventario.java`. Define el ID y obliga a las clases hijas a implementar `getResumen()`.
- **Interfaz:** `service/ProductoOperaciones.java`. Declara qué operaciones debe ofrecer el servicio.
- **Implementación de interfaz:** `service/ProductoService.java` declara `implements ProductoOperaciones`.
- **Sobrescritura:** `@Override` aparece en `Producto.getResumen()` y en los métodos CRUD de `ProductoService`.
- **Polimorfismo:** en `ProductosView.java`, método `mostrarResumen(ElementoInventario elemento)`. Se le pasa un objeto `Producto`, aunque el parámetro es del tipo abstracto `ElementoInventario`. Al llamar `elemento.getResumen()`, Java ejecuta la versión sobrescrita de `Producto`.

## Componentes Vaadin que puede señalar

- `@Route("")`: hace que `ProductosView` sea la vista principal.
- `extends VerticalLayout`: la vista organiza sus componentes verticalmente.
- `HorizontalLayout`: coloca los campos y botones de cada fila horizontalmente.
- `TextField`: recibe el nombre del producto.
- `NumberField`: recibe precio y cantidad.
- `Button`: ejecuta registrar, limpiar, editar y eliminar.
- `Grid`: muestra los productos registrados en filas y columnas.
- `Dialog`: solicita confirmación antes de eliminar.
- `Notification`: muestra mensajes de resultado o validación.

## Preguntas típicas y respuestas cortas

**¿Dónde se guardan los productos?**  
En el atributo `productos` de `ProductoService.java`, que es un `ArrayList` declarado como `List<Producto>`.

**¿Por qué no se guardan permanentemente?**  
Porque el `ArrayList` está en la memoria RAM del proceso. Cuando se detiene o reinicia la aplicación, la memoria se libera y los registros se pierden. Para conservarlos habría que usar almacenamiento persistente, como una base de datos o un archivo, pero no hace parte de este ejercicio.

**¿Cómo se comunican la vista y el servicio?**  
La vista recibe `ProductoOperaciones` en su constructor y llama sus métodos. `ProductoService` implementa esa interfaz y contiene la lógica que trabaja con la lista.

**¿Para qué sirve `VerticalLayout`?**  
Para ubicar los componentes uno debajo del otro dentro de la vista.

**¿Para qué sirve `Grid`?**  
Para presentar una colección de objetos en una tabla con columnas.

**¿Qué hace `ArrayList`?**  
Es una colección que permite almacenar varios objetos y agregarlos, consultarlos y eliminarlos mientras el programa está ejecutándose.

## Cómo ejecutar

Desde la carpeta que contiene `pom.xml`, con JDK 25 instalado:

```bat
mvnw.cmd spring-boot:run
```

Después abre `http://localhost:8080`. La primera ejecución necesita internet para descargar las dependencias Maven.
