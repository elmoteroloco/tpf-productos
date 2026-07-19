package com.elmo.tpf_productos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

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
}
