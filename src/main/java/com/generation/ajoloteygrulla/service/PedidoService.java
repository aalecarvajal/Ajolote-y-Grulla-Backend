package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.dto.PedidoRequestDTO;
import com.generation.ajoloteygrulla.dto.PedidoRespuestaDTO;
import com.generation.ajoloteygrulla.model.DetallePedido;
import com.generation.ajoloteygrulla.model.Pedido;
import com.generation.ajoloteygrulla.model.Producto;
import com.generation.ajoloteygrulla.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EstadoPedidoRepository estadoPedidoRepository;
    private final MetodoPagoRepository metodoPagoRepository;
    private final ProductoRepository productoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         UsuarioRepository usuarioRepository,
                         EstadoPedidoRepository estadoPedidoRepository,
                         MetodoPagoRepository metodoPagoRepository,
                         ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.usuarioRepository = usuarioRepository;
        this.estadoPedidoRepository = estadoPedidoRepository;
        this.metodoPagoRepository = metodoPagoRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional(readOnly = true)
    public List<PedidoRespuestaDTO> listar() {
        return pedidoRepository.findAll().stream().map(PedidoRespuestaDTO::desde).toList();
    }

    @Transactional(readOnly = true)
    public PedidoRespuestaDTO buscarPorId(Integer id) {
        return PedidoRespuestaDTO.desde(obtenerPedido(id));
    }

    @Transactional(readOnly = true)
    public List<PedidoRespuestaDTO> listarPorUsuario(Integer usuarioId) {
        return pedidoRepository.findByUsuarioId(usuarioId).stream().map(PedidoRespuestaDTO::desde).toList();
    }

    @Transactional
    public PedidoRespuestaDTO crear(PedidoRequestDTO dto) {
        if (dto.items() == null || dto.items().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El pedido debe tener al menos un producto");
        }

        Pedido pedido = new Pedido();
        pedido.setUsuario(usuarioRepository.findById(dto.usuarioId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado")));
        pedido.setEstadoPedido(estadoPedidoRepository.findById(dto.estadoPedidoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Estado de pedido no encontrado")));
        if (dto.metodoPagoId() != null) {
            pedido.setMetodoPago(metodoPagoRepository.findById(dto.metodoPagoId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Método de pago no encontrado")));
        }

        BigDecimal total = BigDecimal.ZERO;
        for (PedidoRequestDTO.ItemPedidoDTO item : dto.items()) {
            if (item.cantidad() == null || item.cantidad() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor a 0");
            }
            Producto producto = productoRepository.findById(item.productoId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Producto no encontrado: " + item.productoId()));

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(producto);
            detalle.setCantidad(item.cantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            pedido.agregarDetalle(detalle);

            total = total.add(producto.getPrecio().multiply(BigDecimal.valueOf(item.cantidad())));
        }
        pedido.setTotal(total);

        return PedidoRespuestaDTO.desde(pedidoRepository.save(pedido));
    }

    @Transactional
    public PedidoRespuestaDTO cambiarEstado(Integer pedidoId, Integer estadoPedidoId) {
        Pedido pedido = obtenerPedido(pedidoId);
        pedido.setEstadoPedido(estadoPedidoRepository.findById(estadoPedidoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Estado de pedido no encontrado")));
        return PedidoRespuestaDTO.desde(pedidoRepository.save(pedido));
    }

    private Pedido obtenerPedido(Integer id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado"));
    }
}