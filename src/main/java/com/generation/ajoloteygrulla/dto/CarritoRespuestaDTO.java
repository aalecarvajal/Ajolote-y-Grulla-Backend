package com.generation.ajoloteygrulla.dto;

import java.math.BigDecimal;

public record CarritoRespuestaDTO(
        Integer id,
        Integer usuarioId,
        Integer productoId,
        String nombreProducto,
        String imagen,
        BigDecimal precioUnitario,
        int cantidad,
        BigDecimal subtotal
) {
}