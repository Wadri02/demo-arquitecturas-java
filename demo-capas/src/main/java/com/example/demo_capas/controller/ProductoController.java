/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo_capas.controller;



import com.example.demo_capas.model.Producto;
import com.example.demo_capas.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping("/{id}")
    public ResponseEntity<?> getProducto(@PathVariable Long id) {
        try {
            Producto p = service.obtenerPorId(id);
            Map<String, Object> response = Map.of(
                "id", p.getId(),
                "nombre", p.getNombre(),
                "precio", p.getPrecio(),
                "precioConIva", service.calcularPrecioConIva(p)
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> crearProducto(@RequestBody Producto producto) {
        try {
            Producto creado = service.crear(producto);
            return ResponseEntity.status(201).body(creado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}