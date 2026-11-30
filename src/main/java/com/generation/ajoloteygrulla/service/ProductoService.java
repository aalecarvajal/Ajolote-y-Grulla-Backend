package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Categoria;
import com.generation.ajoloteygrulla.model.Marca;
import com.generation.ajoloteygrulla.model.Producto;
import com.generation.ajoloteygrulla.repository.CategoriaRepository;
import com.generation.ajoloteygrulla.repository.MarcaRepository;
import com.generation.ajoloteygrulla.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final MarcaRepository marcaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository, MarcaRepository marcaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.marcaRepository = marcaRepository;
    }

    public List<Producto> getProducto() {
        return productoRepository.findAll();
    }

    public Producto getProducto(int id) {
        return productoRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("El producto con la id [" + id + "] no existe."));
    }

    public Producto deleteProducto(int id) {
        Producto producto = productoRepository.findById(id).orElse(null);

        if (producto != null) {
            productoRepository.delete(producto);
        }

        return producto;
    }

    public Producto addProducto(Producto p) {
        if (p.getNombre() == null || p.getNombre().isBlank() ||
                p.getDescripcion() == null || p.getDescripcion().isBlank() ||
                p.getAward() == null || p.getAward().isBlank() ||
                p.getPrecio() == null || p.getPrecio().compareTo(BigDecimal.ZERO) < 0 ||
                p.getStock() == null || p.getStock() < 0 ||
                p.getImage_url() == null || p.getImage_url().isBlank() ||
                p.getMarca() == null || p.getMarca().getId() == null ||
                p.getCategoria() == null || p.getCategoria().getId() == null
        ) {
            throw new IllegalArgumentException("Faltan campos obligatorios o hay valores invalidos para crear el producto");
        }


        int marcaId = p.getMarca().getId();
        int categoriaId = p.getCategoria().getId();


        Marca marca = marcaRepository
                .findById(marcaId)
                .orElseThrow(() -> new RuntimeException("El producto con marca id [" + marcaId + "] no existe."));
        Categoria categoria = categoriaRepository
                .findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("El producto con categoria id [" + categoriaId + "] no existe."));

        p.setCategoria(categoria);
        p.setMarca(marca);

        return productoRepository.save(p);
    }

    public Producto update(Integer id, Producto producto) {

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
            if ( producto.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("El precio no puede ser negativo");
            }
            p.setPrecio(producto.getPrecio());
        }

        if (producto.getStock() != null) {
            if ( producto.getStock() < 0) {
                throw new IllegalArgumentException("El stock no puede ser negativo");
            }
            p.setStock(producto.getStock());
        }

        if (producto.getImage_url() != null && !producto.getImage_url().isBlank()) {
            p.setImage_url(producto.getImage_url());
        }

        if (producto.getVideo_url() != null && !producto.getVideo_url().isBlank()) {
            p.setVideo_url(producto.getVideo_url());
        }

        if (producto.getMarca() != null && producto.getMarca().getId() != null) {

            int marcaId = p.getMarca().getId();

            Marca marca = marcaRepository
                    .findById(marcaId)
                    .orElseThrow(() -> new RuntimeException("El producto con marca id [" + marcaId + "] no existe."));

            p.setMarca(marca);
        }

        if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {

            int categoriaId = p.getCategoria().getId();

            Categoria categoria = categoriaRepository
                    .findById(categoriaId)
                    .orElseThrow(() -> new RuntimeException("El producto con categoria id [" + categoriaId + "] no existe."));

            p.setCategoria(categoria);
        }

        return productoRepository.save(p);
    }
}
