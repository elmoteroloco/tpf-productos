package com.elmo.tpf_productos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.elmo.tpf_productos.model.Producto;
import com.elmo.tpf_productos.service.ProductoService;

@RestController
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

@GetMapping("/productos")
public ResponseEntity<List<Producto>> obtenerProductos() {

    return ResponseEntity.ok(
            productoService.obtenerProductos());

}
@GetMapping("/productos/{id}")
public ResponseEntity<Producto> obtenerProductoPorId(@PathVariable Long id) {

    Producto producto = productoService.obtenerProductoPorId(id);

    if (producto == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(producto);
}
@PostMapping("/productos")
public ResponseEntity<Producto> agregarProducto(@RequestBody Producto producto) {

    Producto nuevoProducto = productoService.agregarProducto(producto);

    return ResponseEntity.status(201).body(nuevoProducto);
}
@PutMapping("/productos/{id}")
public ResponseEntity<Producto> actualizarProducto(
        @PathVariable Long id,
        @RequestBody Producto producto) {

    Producto actualizado =
            productoService.actualizarProducto(id, producto);

    if (actualizado == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(actualizado);
}
@DeleteMapping("/productos/{id}")
public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {

    boolean eliminado = productoService.eliminarProducto(id);

    if (!eliminado) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.noContent().build();
}
}
