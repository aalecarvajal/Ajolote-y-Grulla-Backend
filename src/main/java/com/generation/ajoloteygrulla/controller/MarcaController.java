package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.model.Marca;
import com.generation.ajoloteygrulla.service.MarcaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    public List<Marca> getMarca () {
        return marcaService.getMarca();
    }

    @GetMapping("{id}")
    public Marca getMarca(@PathVariable Integer id) {
        return marcaService.getMarca(id);
    }

    @PostMapping
    public ResponseEntity<Marca> postMarca(@RequestBody Marca marca){
        Marca marcaCreada = marcaService.addMarca(marca);

        return ResponseEntity.status(HttpStatus.CREATED).body(marcaCreada);
    }

    @PutMapping("{id}")
    public ResponseEntity<Marca> putMarca(
            @PathVariable Integer id,
            @RequestBody Marca marca
    ){
        Marca marcaActualizada = marcaService.updateMarca(id, marca);

        return ResponseEntity.ok(marcaActualizada);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteMarca (@PathVariable Integer id) {
        marcaService.deleteMarca(id);
        return ResponseEntity.noContent().build();
    }
}
