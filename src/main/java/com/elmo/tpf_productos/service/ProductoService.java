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
                "Notebook Lenovo",
                1250000.0,
                8));
    }

    public List<Producto> obtenerProductos() {
        return productos;
    }
}
