package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.model.Categoria;
import com.generation.ajoloteygrulla.model.Detalle;
import com.generation.ajoloteygrulla.service.DetalleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles")
public class DetalleController {

    private final DetalleService detalleService;

    public DetalleController(DetalleService detalleService){

        this.detalleService = detalleService;
    }

    // Obtener todos los detalles
    @GetMapping
    public ResponseEntity<List<Detalle>> obtenerDetalles(){
        return ResponseEntity.ok(
                detalleService.obtenerDetalles()
        );
    }

    // Obtener detalle por ID
    @GetMapping("/{id}")
    public ResponseEntity<Detalle> obtenerDetallesPorId(@PathVariable Integer id) {
        try {
            Detalle detalle = detalleService.obtenerDetallePorId(id);
            return ResponseEntity.ok(detalle);
        } catch (RuntimeException ex) {
            return ResponseEntity.noContent().build();
        }
    }


    // Crear un detalle
    @PostMapping
    public ResponseEntity<Detalle> crearDetalle(
        @RequestBody Detalle detalle
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleService.crearDetalle(detalle));
    }

    // Actualizar un detalle
    @PutMapping("/{id}")
    public ResponseEntity<Detalle> actualizarDetalle(
            @PathVariable("id") Integer id,
            @RequestBody Detalle detalle
    ) {
        return ResponseEntity.ok(
                detalleService.actualizarDetalle(id, detalle)
        );
    }

    // Eliminar un detalle
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDetalle(
            @PathVariable("id") Integer id
    ) {
        detalleService.eliminarDetalle(id);

        return ResponseEntity.noContent().build();
    }
}
