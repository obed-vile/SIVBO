package com.sivbo.api.controller;

import com.sivbo.api.domain.Producto;
import com.sivbo.api.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@CrossOrigin(origins = "*") // Preparando la configuración CORS para la Defensa Web (Fase 3)
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // Endpoint para el Dashboard: Listar todos los productos
    @GetMapping
    public ResponseEntity<List<Producto>> listarTodos() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    // Endpoint crítico para el POS: Buscar por código de barras al "pistolear"
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<Producto> buscarPorCodigo(@PathVariable String codigo) {
        try {
            return ResponseEntity.ok(productoService.buscarPorCodigo(codigo));
        } catch (RuntimeException e) {
            // Si no existe, devolvemos un código HTTP 404 (Not Found) estándar
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // Endpoint para Abastecimiento: Crear un nuevo producto
    @PostMapping
    public ResponseEntity<Producto> guardarProducto(@RequestBody Producto producto) {
        Producto nuevoProducto = productoService.guardarProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }
}