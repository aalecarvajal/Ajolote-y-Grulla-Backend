package com.generation.ajoloteygrulla.dto;

import com.generation.ajoloteygrulla.model.DetallePedido;
import com.generation.ajoloteygrulla.model.Pedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoRespuestaDTO(
        Integer id,
        Integer usuarioId,
        LocalDateTime fechaPedido,
        BigDecimal total,
        String estado,
        Integer metodoPagoId,
        List<DetalleRespuestaDTO> detalles
) {

    public record DetalleRespuestaDTO(
            Integer productoId,
            Integer cantidad,
            BigDecimal precioUnitario
    ) {
        public static DetalleRespuestaDTO desde(DetallePedido d) {
            return new DetalleRespuestaDTO(
                    d.getProducto().getId(),
                    d.getCantidad(),
                    d.getPrecioUnitario());
        }
    }

    public static PedidoRespuestaDTO desde(Pedido p) {
        return new PedidoRespuestaDTO(
                p.getId(),
                p.getUsuario().getId(),
                p.getFechaPedido(),
                p.getTotal(),
                p.getEstadoPedido().getNombre(),
                p.getMetodoPago() != null ? p.getMetodoPago().getId() : null,
                p.getDetalles().stream().map(DetalleRespuestaDTO::desde).toList());
    }
}