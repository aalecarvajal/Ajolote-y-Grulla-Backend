package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.dto.PedidoRequestDTO;
import com.generation.ajoloteygrulla.dto.PedidoRespuestaDTO;
import com.generation.ajoloteygrulla.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Obtener todos los pedidos
    @GetMapping
    public ResponseEntity<List<PedidoRespuestaDTO>> listar() {
        return ResponseEntity.ok(pedidoService.listar());
    }

    // Obtener un pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<PedidoRespuestaDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    // Obtener los pedidos de un usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<PedidoRespuestaDTO>> listarPorUsuario(@PathVariable Integer usuarioId) {
        return ResponseEntity.ok(pedidoService.listarPorUsuario(usuarioId));
    }

    // Crear un pedido con sus detalles
    @PostMapping
    public ResponseEntity<PedidoRespuestaDTO> crear(@RequestBody PedidoRequestDTO dto) {
        return ResponseEntity.status(201).body(pedidoService.crear(dto));
    }

    // Cambiar el estado de un pedido
    @PutMapping("/{id}/estado/{estadoPedidoId}")
    public ResponseEntity<PedidoRespuestaDTO> cambiarEstado(
            @PathVariable Integer id,
            @PathVariable Integer estadoPedidoId) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, estadoPedidoId));
    }
}