package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.model.Producto;
import com.generation.ajoloteygrulla.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> getProductos () {
        return productoService.getProducto();
    }

    @GetMapping("/{id}")
    public Producto getProductos (@PathVariable Integer id) {
        return productoService.getProducto(id);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Producto> postProduct (
            @RequestPart("producto") Producto producto,
            @RequestPart(value = "image") MultipartFile image,
            @RequestPart(value = "video", required = false) MultipartFile video
            ) throws IOException {
        Producto prodCreado = productoService.addProducto(producto, image, video);
        return ResponseEntity.status(HttpStatus.CREATED).body(prodCreado);
    }

    @PutMapping(value = "/{id}" ,consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Producto> putProduct (
            @PathVariable Integer id,
            @RequestPart(value =  "producto", required = false) Producto producto,
            @RequestPart(value = "image", required = false) MultipartFile image,
            @RequestPart(value = "video", required = false) MultipartFile video
    ) throws IOException {
        Producto prodActualizado = productoService.update(id, producto, image, video);
        return ResponseEntity.ok(prodActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct (@PathVariable Integer id) throws IOException {
        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
}
