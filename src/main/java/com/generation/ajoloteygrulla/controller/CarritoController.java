package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.dto.*;
import com.generation.ajoloteygrulla.service.CarritoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    // OBTENER CARRITO

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<CarritoRespuestaDTO>> obtenerCarrito(
            @PathVariable Integer usuarioId) {

        return ResponseEntity.ok(
                carritoService.obtenerPorUsuario(usuarioId)
        );
    }

    // AGREGAR PRODUCTO

    @PostMapping
    public ResponseEntity<CarritoRespuestaDTO> agregarProducto(
            @RequestBody CarritoRequestDTO solicitud) {

        return ResponseEntity.ok(
                carritoService.agregarProducto(solicitud)
        );
    }

    // ACTUALIZAR CANTIDAD

    @PatchMapping("/usuario/{usuarioId}/{id}")
    public ResponseEntity<CarritoRespuestaDTO> actualizarCantidad(
            @PathVariable Integer usuarioId,
            @PathVariable Integer id,
            @RequestBody CarritoActualizarCantidadDTO solicitud) {

        return ResponseEntity.ok(
                carritoService.actualizarCantidad(
                        usuarioId,
                        id,
                        solicitud
                )
        );
    }

    // ELIMINAR PRODUCTO

    @DeleteMapping("/usuario/{usuarioId}/{id}")
    public ResponseEntity<Void> eliminarProducto(
            @PathVariable Integer usuarioId,
            @PathVariable Integer id) {

        carritoService.eliminarProducto(usuarioId, id);

        return ResponseEntity.noContent().build();
    }

    // VACIAR CARRITO

    @DeleteMapping("/usuario/{usuarioId}")
    public ResponseEntity<Void> vaciarCarrito(
            @PathVariable Integer usuarioId) {

        carritoService.vaciarCarrito(usuarioId);

        return ResponseEntity.noContent().build();
    }

    // OBTENER TOTAL

    @GetMapping("/usuario/{usuarioId}/total")
    public ResponseEntity<BigDecimal> obtenerTotal(
            @PathVariable Integer usuarioId) {

        return ResponseEntity.ok(
                carritoService.calcularTotal(usuarioId)
        );
    }
}