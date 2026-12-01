package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.model.EstadoPedido;
import com.generation.ajoloteygrulla.service.EstadoPedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estados-pedido")
public class EstadoPedidoController {

    private final EstadoPedidoService estadoPedidoService;

    public EstadoPedidoController(EstadoPedidoService estadoPedidoService){

        this.estadoPedidoService = estadoPedidoService;
    }

    // Obtener todos los estados de pedido
    @GetMapping
    public ResponseEntity<List<EstadoPedido>> obtenerEstadosPedido(){
        return ResponseEntity.ok(
                estadoPedidoService.obtenerEstadosPedido()
        );
    }

    // Obtener estado de pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<EstadoPedido> obtenerEstadoPedidoPorId(@PathVariable Integer id) {
        try {
            EstadoPedido estadoPedido = estadoPedidoService.obtenerEstadoPedidoPorId(id);
            return ResponseEntity.ok(estadoPedido);
        } catch (RuntimeException ex) {
            return ResponseEntity.noContent().build();
        }
    }

    // Crear un estado de pedido
    @PostMapping
    public ResponseEntity<EstadoPedido> crearEstadoPedido(
            @RequestBody EstadoPedido estadoPedido
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estadoPedidoService.crearEstadoPedido(estadoPedido));
    }

    // Actualizar un estado de pedido
    @PutMapping("/{id}")
    public ResponseEntity<EstadoPedido> actualizarEstadoPedido(
            @PathVariable("id") Integer id,
            @RequestBody EstadoPedido estadoPedido
    ) {
        return ResponseEntity.ok(
                estadoPedidoService.actualizarEstadoPedido(id, estadoPedido)
        );
    }

    // Eliminar un estado de pedido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEstadoPedido(
            @PathVariable("id") Integer id
    ) {
        estadoPedidoService.eliminarEstadoPedido(id);

        return ResponseEntity.noContent().build();
    }
}
