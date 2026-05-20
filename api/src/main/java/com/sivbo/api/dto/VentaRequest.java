package com.sivbo.api.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VentaRequest {
    private Integer idUsuario; // ID del cajero que atiende
    private String comprobante; // Número de boleta/factura
    private List<ItemCarrito> items; // Lista de productos seleccionados

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemCarrito {
        private Integer idProducto;
        private Integer cantidad;
    }
}