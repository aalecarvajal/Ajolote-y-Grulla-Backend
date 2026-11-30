package com.generation.ajoloteygrulla.dto;

import java.util.List;

public record PedidoRequestDTO(
        Integer usuarioId,
        Integer estadoPedidoId,
        Integer metodoPagoId,
        List<ItemPedidoDTO> items
) {
    public record ItemPedidoDTO(Integer productoId, Integer cantidad) {
    }
}