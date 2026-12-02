package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.model.Caracteristica;
import com.generation.ajoloteygrulla.model.Categoria;
import com.generation.ajoloteygrulla.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService){

        this.categoriaService = categoriaService;
    }

    // Obtener todas las categorias
    @GetMapping
    public ResponseEntity<List<Categoria>> obtenerCategorias(){
        return ResponseEntity.ok(
                categoriaService.obtenerCategorias()
        );
    }

    // Obtener categoria por ID
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerCategoriaPorId(@PathVariable Integer id) {
        try {
            Categoria categoria = categoriaService.obtenerCategoriaPorId(id);
            return ResponseEntity.ok(categoria);
        } catch (RuntimeException ex) {
            return ResponseEntity.noContent().build();
        }
    }

    // Crear una categoria
    @PostMapping
    public ResponseEntity<Categoria> crearCategoria(
        @RequestBody Categoria categoria
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.crearCategoria(categoria));
    }

    // Actualizar una categoria
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizarCategoria(
            @PathVariable("id") Integer id,
            @RequestBody Categoria categoria
    ) {
        return ResponseEntity.ok(
                categoriaService.actualizarCategoria(id, categoria)
        );
    }

    // Eliminar una categoria
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(
            @PathVariable("id") Integer id
    ) {
        categoriaService.eliminarCategoria(id);

        return ResponseEntity.noContent().build();
    }
}
