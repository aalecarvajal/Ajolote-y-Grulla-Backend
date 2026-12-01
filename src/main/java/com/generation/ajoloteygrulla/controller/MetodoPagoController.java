package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.model.MetodoPago;
import com.generation.ajoloteygrulla.service.MetodoPagoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metodos-pago")
@CrossOrigin(origins = "*")
public class MetodoPagoController {

    private final MetodoPagoService metodoPagoService;

    public MetodoPagoController(MetodoPagoService metodoPagoService) {
        this.metodoPagoService = metodoPagoService;
    }

    // Obtener todos los métodos de pago
    @GetMapping
    public ResponseEntity<List<MetodoPago>> obtenerMetodosPago() {
        return ResponseEntity.ok(
                metodoPagoService.obtenerMetodosPago()
        );
    }

    // Obtener un método de pago por ID
    @GetMapping("/{id}")
    public ResponseEntity<MetodoPago> obtenerMetodoPagoPorId(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(
                metodoPagoService.obtenerMetodoPagoPorId(id)
        );
    }

    // Crear un método de pago
    @PostMapping
    public ResponseEntity<MetodoPago> crearMetodoPago(@RequestBody MetodoPago metodoPago) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(metodoPagoService.crearMetodoPago(metodoPago));
    }

    // Actualizar un método de pago
    @PutMapping("/{id}")
    public ResponseEntity<MetodoPago> actualizarMetodoPago(
            @PathVariable("id") Integer id,
            @RequestBody MetodoPago metodoPago) {
        return ResponseEntity.ok(
                metodoPagoService.actualizarMetodoPago(id, metodoPago)
        );
    }

    // Eliminar un método de pago
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMetodoPago(@PathVariable("id") Integer id) {
        metodoPagoService.eliminarMetodoPago(id);
        return ResponseEntity.noContent().build();
    }
}