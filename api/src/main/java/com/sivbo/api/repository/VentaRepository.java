package com.sivbo.api.repository;

import com.sivbo.api.domain.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {

    // Método automático para buscar una venta por su número de boleta/factura.
    // Esto será fundamental para el módulo de devoluciones o consultas de auditoría.
    Optional<Venta> findByComprobante(String comprobante);
}