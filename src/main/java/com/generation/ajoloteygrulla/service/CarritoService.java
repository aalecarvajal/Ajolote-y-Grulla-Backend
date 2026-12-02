package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.dto.*;
import com.generation.ajoloteygrulla.model.Carrito;
import com.generation.ajoloteygrulla.model.Producto;
import com.generation.ajoloteygrulla.model.Usuario;
import com.generation.ajoloteygrulla.repository.CarritoRepository;
import com.generation.ajoloteygrulla.repository.ProductoRepository;
import com.generation.ajoloteygrulla.repository.UsuarioRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;

    // INYECCIÓN DE DEPENDENCIAS

    public CarritoService(
            CarritoRepository carritoRepository,
            UsuarioRepository usuarioRepository,
            ProductoRepository productoRepository) {

        this.carritoRepository = carritoRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
    }

    // OBTENER CARRITO DE UN USUARIO

    @Transactional(readOnly = true)
    public List<CarritoRespuestaDTO> obtenerPorUsuario(
            Integer usuarioId) {

        buscarUsuario(usuarioId);

        return carritoRepository.findByUsuario_Id(usuarioId)
                .stream()
                .map(this::convertirDTO)
                .toList();
    }

    // AGREGAR PRODUCTO AL CARRITO

    @Transactional
    public CarritoRespuestaDTO agregarProducto(
            CarritoRequestDTO solicitud) {

        validarCantidad(solicitud.cantidad());

        Usuario usuario = buscarUsuario(solicitud.usuarioId());

        Producto producto = buscarProducto(
                solicitud.productoId()
        );

        Carrito carrito = carritoRepository
                .findByUsuario_IdAndProducto_Id(
                        solicitud.usuarioId(),
                        solicitud.productoId()
                )
                .orElseGet(() ->
                        new Carrito(producto, 0, usuario)
                );

        long nuevaCantidad =
                (long) carrito.getCantidad() + solicitud.cantidad();

        validarStock(producto, nuevaCantidad);

        carrito.setCantidad((int) nuevaCantidad);

        return convertirDTO(carritoRepository.save(carrito));
    }

    // ACTUALIZAR CANTIDAD

    @Transactional
    public CarritoRespuestaDTO actualizarCantidad(
            Integer usuarioId,
            Integer id,
            CarritoActualizarCantidadDTO solicitud) {

        validarCantidad(solicitud.cantidad());

        Carrito carrito = buscarRegistro(usuarioId, id);

        validarStock(
                carrito.getProducto(),
                solicitud.cantidad()
        );

        carrito.setCantidad(solicitud.cantidad());

        return convertirDTO(carritoRepository.save(carrito));
    }

    // ELIMINAR PRODUCTO DEL CARRITO

    @Transactional
    public void eliminarProducto(
            Integer usuarioId,
            Integer id) {

        Carrito carrito = buscarRegistro(usuarioId, id);

        carritoRepository.delete(carrito);
    }

    // VACIAR CARRITO

    @Transactional
    public void vaciarCarrito(Integer usuarioId) {

        buscarUsuario(usuarioId);

        carritoRepository.deleteByUsuario_Id(usuarioId);
    }

    // CALCULAR TOTAL DEL CARRITO

    @Transactional(readOnly = true)
    public BigDecimal calcularTotal(Integer usuarioId) {

        buscarUsuario(usuarioId);

        return carritoRepository.findByUsuario_Id(usuarioId)
                .stream()
                .map(carrito ->
                        convertirDTO(carrito).subtotal()
                )
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // ==============================
    //       MÉTODOS AUXILIARES
    // ==============================

    private Usuario buscarUsuario(Integer id) {

        if (id == null || id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El identificador del usuario no es válido"
            );
        }

        return usuarioRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Usuario no encontrado"
                        )
                );
    }

    private Producto buscarProducto(Integer id) {

        if (id == null || id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El identificador del producto no es válido"
            );
        }

        return productoRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Producto no encontrado"
                        )
                );
    }

    private Carrito buscarRegistro(
            Integer usuarioId,
            Integer id) {

        return carritoRepository
                .findByIdAndUsuario_Id(id, usuarioId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Producto no encontrado en el carrito"
                        )
                );
    }

    private void validarCantidad(Integer cantidad) {

        if (cantidad == null || cantidad <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La cantidad debe ser mayor a cero"
            );
        }
    }

    private void validarStock(
            Producto producto,
            long cantidad) {

        if (cantidad > producto.getStock()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Stock insuficiente"
            );
        }
    }

    private CarritoRespuestaDTO convertirDTO(Carrito carrito) {

        Producto producto = carrito.getProducto();

        BigDecimal precio = producto.getPrecio();

        BigDecimal subtotal = precio.multiply(
                BigDecimal.valueOf(carrito.getCantidad())
        );

        return new CarritoRespuestaDTO(
                carrito.getId(),
                carrito.getUsuario().getId(),
                producto.getId(),
                producto.getNombre(),
                producto.getImage_url(),
                precio,
                carrito.getCantidad(),
                subtotal
        );
    }
}