package com.sivbo.api.service;

import com.sivbo.api.domain.*;
import com.sivbo.api.dto.VentaRequest;
import com.sivbo.api.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private DetalleVentaRepository detalleVentaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository; // Lo usaremos para validar al cajero

    @Transactional
    public Venta registrarVenta(VentaRequest request) {
        // 1. Validar que el usuario (cajero) exista
        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Cajero no encontrado. ID: " + request.getIdUsuario()));

        // 2. Crear la cabecera de la Venta (inicialmente con total 0)
        Venta venta = Venta.builder()
                .usuario(usuario)
                .comprobante(request.getComprobante())
                .total(BigDecimal.ZERO)
                .build();

        // Guardamos la cabecera para generar el idVenta requerido por las llaves foráneas
        venta = ventaRepository.save(venta);

        BigDecimal totalVenta = BigDecimal.ZERO;
        List<DetalleVenta> detalles = new ArrayList<>();

        // 3. Procesar cada producto del carrito de compras
        for (VentaRequest.ItemCarrito item : request.getItems()) {
            Producto producto = productoRepository.findById(item.getIdProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado. ID: " + item.getIdProducto()));

            // Regla de Negocio Crítica (Fail-Fast): Validar stock antes de vender
            if (producto.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + producto.getNombre()
                        + ". Solicitado: " + item.getCantidad() + ", Disponible: " + producto.getStock());
            }

            // Supongamos un precio fijo o que el producto de tu inventario ya tiene un costo base.
            // Para este ejemplo usaremos un precio simulado de 5.50 o puedes extender tu entidad Producto luego.
            BigDecimal precioSimulado = new BigDecimal("5.50");
            BigDecimal subtotal = precioSimulado.multiply(new BigDecimal(item.getCantidad()));
            totalVenta = totalVenta.add(subtotal);

            // Construir el registro de detalle
            DetalleVenta detalle = DetalleVenta.builder()
                    .venta(venta)
                    .producto(producto)
                    .cantidad(item.getCantidad())
                    .precioUnitario(precioSimulado)
                    .subtotal(subtotal)
                    .build();

            detalles.add(detalle);
        }

        // 4. Guardar masivamente todos los detalles de la venta
        detalleVentaRepository.saveAll(detalles);

        // 5. Actualizar el monto total real en la cabecera de la venta
        venta.setTotal(totalVenta);
        return ventaRepository.save(venta);
    }
}