package com.sivbo.api.service;

import com.sivbo.api.domain.Producto;
import com.sivbo.api.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // Obtener todos los productos activos
    @Transactional(readOnly = true)
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    // Buscar un producto por código de barras para el módulo POS
    // Buscar un producto por código de barras para el módulo POS
    @Transactional(readOnly = true)
    public Producto buscarPorCodigo(String codigo) {
        return productoRepository.findByCodigoBarras(codigo)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con el código: " + codigo));
    }

    // Método transaccional crítico: Registrar o actualizar un producto
    @Transactional
    public Producto guardarProducto(Producto producto) {
        // Regla de negocio implícita: asegurar que el estado inicial siempre sea activo
        if (producto.getEstado() == null) {
            producto.setEstado(true);
        }
        return productoRepository.save(producto);
    }
}