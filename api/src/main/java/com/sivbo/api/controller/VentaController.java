package com.sivbo.api.controller;

import com.sivbo.api.domain.Venta;
import com.sivbo.api.dto.VentaRequest;
import com.sivbo.api.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ventas")
@CrossOrigin(origins = "*") // Preparando la configuración para tu defensa web
public class VentaController {

    @Autowired
    private VentaService ventaService;

    // Endpoint crítico del POS: Registrar una nueva venta
    @PostMapping
    public ResponseEntity<Venta> registrarVenta(@RequestBody VentaRequest request) {
        // Toda la lógica compleja de stock y matemática está delegada al VentaService
        Venta nuevaVenta = ventaService.registrarVenta(request);

        // Devolvemos 201 Created confirmando que la transacción ACID fue exitosa
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaVenta);
    }
}