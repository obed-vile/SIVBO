package com.sivbo.api.repository;

import com.sivbo.api.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    // Método automático para buscar por código de barras (usado en el POS en tiempo real)
    Optional<Producto> findByCodigoBarras(String codigoBarras);

    // Query JPQL personalizada para el Dashboard: Alertas de stock mínimo o vencimiento
    @Query("SELECT p FROM Producto p WHERE p.stock <= p.stockMinimo AND p.estado = true")
    List<Producto> buscarProductosConBajoStock();
}