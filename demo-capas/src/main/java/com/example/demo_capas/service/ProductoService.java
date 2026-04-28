/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo_capas.service;



import com.example.demo_capas.model.Producto;
import com.example.demo_capas.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repo;

    public Producto obtenerPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto crear(Producto producto) {
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            throw new IllegalArgumentException("Nombre requerido");
        }
        if (producto.getPrecio() < 0) {
            throw new IllegalArgumentException("Precio no puede ser negativo");
        }
        return repo.save(producto);
    }

    public double calcularPrecioConIva(Producto producto) {
        return producto.getPrecio() * 1.12;
    }
}
