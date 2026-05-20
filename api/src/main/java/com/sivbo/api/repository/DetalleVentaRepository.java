package com.sivbo.api.repository;

import com.sivbo.api.domain.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Integer> {

    // Método automático para extraer todo el detalle (productos) de una venta específica.
    // Spring Boot es lo suficientemente inteligente para leer "findByVentaIdVenta" y hacer el JOIN correcto.
    List<DetalleVenta> findByVentaIdVenta(Integer idVenta);
}