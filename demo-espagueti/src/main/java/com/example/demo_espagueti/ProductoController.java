package com.example.demo_espagueti;

// ProductoController.java — estilo espagueti

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    // Conexión a BD directamente aquí (sin capa Repository)
    @Autowired
    private JdbcTemplate jdbc;

    @GetMapping("/{id}")
    public ResponseEntity<?> getProducto(@PathVariable Long id) {
        // Validación, lógica y acceso a BD todo mezclado
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("ID inválido");
        }

        try {
            // SQL directo en el Controller
            String sql = "SELECT * FROM productos WHERE id = ?";
            Map<String, Object> row = jdbc.queryForMap(sql, id);

            // Construcción manual del response aquí mismo
            Map<String, Object> response = new HashMap<>();
            response.put("id", row.get("id"));
            response.put("nombre", row.get("nombre"));
            response.put("precio", row.get("precio"));

            // "Lógica de negocio" mezclada
            double precio = (double) row.get("precio");
            if (precio < 0) {
                return ResponseEntity.badRequest().body("Precio no puede ser negativo");
            }
            response.put("precioConIva", precio * 1.12);

            return ResponseEntity.ok(response);

        } catch (EmptyResultDataAccessException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> crearProducto(@RequestBody Map<String, Object> body) {
        // Validaciones, lógica e INSERT todo junto
        String nombre = (String) body.get("nombre");
        Double precio = (Double) body.get("precio");

        if (nombre == null || nombre.isBlank()) {
            return ResponseEntity.badRequest().body("Nombre requerido");
        }
        if (precio == null || precio < 0) {
            return ResponseEntity.badRequest().body("Precio inválido");
        }

        // INSERT directo desde el controller
        jdbc.update("INSERT INTO productos (nombre, precio) VALUES (?, ?)", nombre, precio);

        return ResponseEntity.status(201).body("Producto creado");
    }
}