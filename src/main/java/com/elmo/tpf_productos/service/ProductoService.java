package com.elmo.tpf_productos.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.elmo.tpf_productos.model.Producto;

@Service
public class ProductoService {

    private final List<Producto> productos = new ArrayList<>();

public ProductoService() {

    productos.add(new Producto(
            1L,
            "Café Colombia Premium 1 kg",
            18500.0,
            25));

    productos.add(new Producto(
            2L,
            "Té Earl Grey 100 saquitos",
            7200.0,
            18));

    productos.add(new Producto(
            3L,
            "Azúcar Mascabo 1 kg",
            3100.0,
            40));

    productos.add(new Producto(
            4L,
            "Whisky Escocés 750 ml",
            68500.0,
            8));

    productos.add(new Producto(
            5L,
            "Jamón Cocido Feteado 500 g",
            8900.0,
            12));

    productos.add(new Producto(
            6L,
            "Queso Cheddar Feteado 500 g",
            9600.0,
            10));
}
    public List<Producto> obtenerProductos() {
        return productos;
    }
public Producto obtenerProductoPorId(Long id) {

    for (Producto producto : productos) {
        if (producto.getId().equals(id)) {
            return producto;
        }
    }

    return null;
}
public Producto agregarProducto(Producto producto) {

    productos.add(producto);

    return producto;
}
public Producto actualizarProducto(Long id, Producto productoActualizado) {

    for (Producto producto : productos) {

        if (producto.getId().equals(id)) {

            producto.setNombre(productoActualizado.getNombre());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setStock(productoActualizado.getStock());

            return producto;
        }
    }

    return null;
}
public boolean eliminarProducto(Long id) {

    return productos.removeIf(
            producto -> producto.getId().equals(id)
    );
}
}
