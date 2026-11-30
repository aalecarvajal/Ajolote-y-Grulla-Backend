package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Categoria;
import com.generation.ajoloteygrulla.model.Producto;
import com.generation.ajoloteygrulla.repository.CategoriaRepository;
import com.generation.ajoloteygrulla.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final MarcaRepository marcaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Producto> getProducto() {
        return productoRepository.findAll();
    }

    public Producto getProducto(Long id) {
        return productoRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("El producto con la id [" + id + "] no existe."));
    }

    public Producto deleteProducto(Long id) {
        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto != null) {
            productoRepository.delete(producto);
        }

        return producto;
    }

    public Producto addProducto(Producto p) {
        if (p.getNombre() != null && p.getDescripcion() != null &&
                !p.getNombre().isBlank() && !p.getDescripcion().isBlank() &&
                p.getMarca().getId() != null && p.getCategoria().getId() != null) {

            Long marcaId = p.getMarca().getId();
            Long categoriaId = p.getCategoria().getId();


            Categoria marca = marcaRepository
                    .findById(marcaId)
                    .orElseThrow(() -> new RuntimeException("El producto con marca id [" + marcaId + "] no existe."));
            Categoria categoria = categoriaRepository
                    .findById(categoriaId)
                    .orElseThrow(() -> new RuntimeException("El producto con categoria id [" + categoriaId + "] no existe."));

            p.setCategoria(categoria);
            p.setMarca(marca);

            return productoRepository.save(p);
        }

        return p;
    }

    public Producto update(Long id, Producto producto) {

        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El producto con la id [" + id + "] no existe."));

        if (producto.getNombre() != null && !producto.getNombre().isBlank()) {
            p.setNombre(producto.getNombre());
        }

        if (producto.getDescripcion() != null && !producto.getDescripcion().isBlank()) {
            p.setDescripcion(producto.getDescripcion());
        }

        if (producto.getAward() != null && !producto.getAward().isBlank()) {
            p.setAward(producto.getAward());
        }

        if (producto.getPrecio() != null) {
            p.setPrecio(producto.getPrecio());
        }

        if (producto.getStock() != null) {
            p.setStock(producto.getStock());
        }

        if (producto.getImage_url() != null && !producto.getImage_url().isBlank()) {
            p.setImage_url(producto.getImage_url());
        }

        if (producto.getVideo_url() != null && !producto.getVideo_url().isBlank()) {
            p.setVideo_url(producto.getVideo_url());
        }

        if (producto.getMarca() != null && producto.getMarca().getId() != null) {

            Long marcaId = p.getMarca().getId();

            Categoria marca = marcaRepository
                    .findById(marcaId)
                    .orElseThrow(() -> new RuntimeException("El producto con marca id [" + marcaId + "] no existe."));

            p.setMarca(marca);
        }

        if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {

            Long categoriaId = p.getCategoria().getId();

            Categoria categoria = categoriaRepository
                    .findById(categoriaId)
                    .orElseThrow(() -> new RuntimeException("El producto con categoria id [" + categoriaId + "] no existe."));

            p.setCategoria(categoria);
        }

        return productoRepository.save(p);
    }
}
