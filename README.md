# Gestor de Productos

Aplicación académica de escritorio web construida con Java, Spring Boot y Vaadin Flow. Tiene una sola vista y permite registrar, consultar, modificar y eliminar productos. Los productos se guardan en un `ArrayList` en memoria.

## Requisitos

- JDK 25 (el proyecto original ya estaba configurado para Java 25).
- Maven Wrapper incluido.
- Conexión a internet en el primer inicio para descargar dependencias.

## Ejecutar en Windows

Abre una terminal en la carpeta del proyecto y ejecuta:

```bat
mvnw.cmd spring-boot:run
```

Luego abre http://localhost:8080.

Para compilar y ejecutar las pruebas:

```bat
mvnw.cmd test
mvnw.cmd package
```

## Estructura principal

- `src/main/java/com/example/Application.java`: inicia Spring Boot y configura Vaadin.
- `model/ElementoInventario.java`: clase abstracta con el ID y el método abstracto `getResumen()`.
- `model/Producto.java`: clase del producto; hereda de `ElementoInventario` y encapsula nombre, precio y cantidad.
- `service/ProductoOperaciones.java`: interfaz que define las operaciones CRUD.
- `service/ProductoService.java`: implementa la interfaz y administra el `ArrayList`.
- `view/ProductosView.java`: única vista Vaadin; contiene el formulario, la tabla y las acciones.
- `src/main/resources/application.properties`: configuración básica del servidor.
- `src/main/resources/META-INF/resources/styles.css`: pequeños ajustes visuales, sin librerías externas.

## CRUD

- **Create:** `ProductosView.guardarProducto()` llama a `ProductoService.registrar()`.
- **Read:** `ProductosView.actualizarTabla()` llama a `ProductoService.listar()` y carga el `Grid`.
- **Update:** `ProductosView.cargarProducto()` carga los datos en el formulario; `guardarProducto()` llama a `ProductoService.actualizar()`.
- **Delete:** `ProductosView.confirmarEliminacion()` pide confirmación y llama a `ProductoService.eliminar()`.

## Conceptos POO para la sustentación

- **Clase y objeto:** `Producto` es la clase; cada producto registrado es un objeto.
- **Encapsulamiento:** los atributos de `Producto` son `private`; se accede mediante getters y setters.
- **Constructor:** `Producto(long id, String nombre, double precio, int cantidad)` inicializa el objeto.
- **Herencia:** `Producto extends ElementoInventario`.
- **Clase abstracta:** `ElementoInventario` no se instancia directamente y declara `getResumen()`.
- **Interfaz:** `ProductoOperaciones` declara el contrato CRUD.
- **Implementación:** `ProductoService implements ProductoOperaciones`.
- **Polimorfismo:** `mostrarResumen(ElementoInventario elemento)` recibe el tipo abstracto y se le pasa un `Producto`; se ejecuta la versión sobrescrita del método.
- **Sobrescritura:** `Producto.getResumen()` implementa el método abstracto usando `@Override`. Los métodos de `ProductoService` también usan `@Override` al implementar la interfaz.

## Importante sobre los datos

El `ArrayList` vive en la memoria de la aplicación. Al detener o reiniciar el servidor, los productos registrados desaparecen. Es intencional para cumplir el requisito de no usar base de datos.




## 🎥 Video de sustentación del proyecto

- **el video no se pudo subir directamente al repositorio, debido al peso del video el cual superaba los limites de github, por lo cual optamos por una segunda opción que era la mas viable. Usar un link que lo dirigiera a una carpeta de Drive la cual contiene el video.**

En el siguiente enlace se encuentra el video donde se presenta la sustentación del proyecto :
https://drive.google.com/drive/folders/1fwNOHYG_nNeLKv6wL2F7eEltBrPMi_FY?usp=drive_link

