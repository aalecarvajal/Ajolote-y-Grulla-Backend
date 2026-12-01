package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.dto.UsuarioRespuestaDTO;
import com.generation.ajoloteygrulla.model.Caracteristica;
import com.generation.ajoloteygrulla.service.CaracteristicaService;
import com.generation.ajoloteygrulla.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/caracteristicas")
public class CaracteristicaController {

    private final CaracteristicaService caracteristicaService;
    private final ProductoService productoService;

    public CaracteristicaController(CaracteristicaService caracteristicaService, ProductoService productoService){

        this.caracteristicaService = caracteristicaService;
        this.productoService = productoService;
    }

    // Obtener todas las caracteristicas
    @GetMapping
    public ResponseEntity<List<Caracteristica>> obtenerCaracteristicas(){
        return ResponseEntity.ok(
                caracteristicaService.obtenerCaracteristicas()
        );
    }

    // Obtener caracteristica por ID
    @GetMapping("/{id}")
    public ResponseEntity<Caracteristica> obtenerCaracteristicaPorId(@PathVariable Integer id) {
        try {
            Caracteristica caracteristica = caracteristicaService.obtenerCaracteristicaPorId(id);
            return ResponseEntity.ok(caracteristica);
        } catch (RuntimeException ex) {
            return ResponseEntity.noContent().build();
        }
    }


    // Crear una caracteristica
    @PostMapping
    public ResponseEntity<Caracteristica> crearCaracteristica(
        @RequestBody Caracteristica caracteristica
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(caracteristicaService.crearCaracteristica(caracteristica));
    }

    // Actualizar una caracteristica
    @PutMapping("/{id}")
    public ResponseEntity<Caracteristica> actualizarCaracteristica(
            @PathVariable("id") Integer id,
            @RequestBody Caracteristica caracteristica
    ) {
        return ResponseEntity.ok(
                caracteristicaService.actualizarCaracteristica(id, caracteristica)
        );
    }

    // Eliminar una caracteristica
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCaracteristica(
            @PathVariable("id") Integer id
    ) {
        caracteristicaService.eliminarCaracteristica(id);

        return ResponseEntity.noContent().build();
    }
}
