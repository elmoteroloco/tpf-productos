# TPF - Java Backend

Trabajo Final Práctico correspondiente al curso de Java BE - Talento Tech.

## Descripción

API REST desarrollada con Spring Boot como entrega final del curso.

El proyecto implementa una gestión básica de productos utilizando una arquitectura simple separada en capas:

- **Controller:** expone los endpoints REST.
- **Service:** contiene la lógica de negocio y administración de datos.
- **Model:** representa la entidad Producto.

Actualmente los datos se manejan en memoria mediante una lista (`ArrayList`), según los requerimientos del trabajo práctico.

---

## Tecnologías utilizadas

- Java 17
- Spring Boot 3.5.4
- Spring Web
- Maven

---

## Estructura del proyecto (sintesis)

```bash
src
└── main
    └── java
        └── com
            └── elmo
                └── tpf_productos
                    ├── controller
                    │    └── /ProductoController.java
                    ├── model
                    │    └── /Producto.java
                    └── service
                    │    └── /ProductoService.java
                    └── /TpfProductosApplication.java
```

---

## Modelo de clases

```mermaid
classDiagram

class Producto {
    -Long id
    -String nombre
    -Double precio
    -Integer stock
}

class ProductoService {
    -List~Producto~ productos
    +List~Producto~ obtenerProductos()
    +Producto obtenerProductoPorId(Long id)
    +Producto agregarProducto(Producto producto)
    +Producto actualizarProducto(Long id, Producto productoActualizado)
    +boolean eliminarProducto(Long id)
}

class ProductoController {
    -ProductoService productoService
    +ResponseEntity obtenerProductos()
    +ResponseEntity obtenerProductoPorId(Long id)
    +ResponseEntity agregarProducto(Producto producto)
    +ResponseEntity actualizarProducto(Long id, Producto producto)
    +ResponseEntity eliminarProducto(Long id)
}

ProductoService --> Producto
ProductoController --> ProductoService
```
---

## Endpoints disponibles

### Obtener todos los productos

```bash
GET /productos
```

Ejemplo:
```bash
http://localhost:8080/productos
```

Respuesta:
```json
[
  {
    "id":1,
    "nombre":"Café Colombia Premium 1 kg",
    "precio":18500.0,
    "stock":25
  }
]
```

### Obtener producto por ID
```bash
GET /productos/{id}
```
Ejemplo:
```bash
http://localhost:8080/productos/1
```

### Crear producto
Ejemplo:
```bash
POST /productos
```
Recibe un objeto Producto en formato JSON.

### Actualizar producto
```bash
PUT /productos/{id}
```
Permite modificar los datos de un producto existente.

### Eliminar producto
```bash
DELETE /productos/{id}
```
Elimina un producto mediante su identificador.

---
## Ejecución del proyecto

Desde la carpeta raíz:
```bash
./mvnw spring-boot:run
```

La aplicación queda disponible en:
```bash
http://localhost:8080
```

## Autor

César Eduardo Ramos y Del Carmine
