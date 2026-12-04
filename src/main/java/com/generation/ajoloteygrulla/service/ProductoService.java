package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.dto.MediaResponse;
import com.generation.ajoloteygrulla.model.Categoria;
import com.generation.ajoloteygrulla.model.Marca;
import com.generation.ajoloteygrulla.model.MediaTipo;
import com.generation.ajoloteygrulla.model.Producto;
import com.generation.ajoloteygrulla.repository.CategoriaRepository;
import com.generation.ajoloteygrulla.repository.MarcaRepository;
import com.generation.ajoloteygrulla.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMediaService productoMediaService;
    private final CategoriaRepository categoriaRepository;
    private final MarcaRepository marcaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository, MarcaRepository marcaRepository, ProductoMediaService productoMediaService) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.marcaRepository = marcaRepository;
        this.productoMediaService = productoMediaService;
    }

    public List<Producto> getProducto() {
        return productoRepository.findAll();
    }


    public List<Producto> getProductosConDetalles() {
        return productoRepository.findAllWithDetails();
    }

    public Producto getProducto(Integer id) {
        return productoRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("El producto con la id [" + id + "] no existe."));
    }

    public void deleteProducto(Integer id) throws IOException {
        Producto p = productoRepository.findById(id).orElse(null);

        if (p != null) {
            if (p.getImagePublicId() != null && !p.getImagePublicId().isBlank()) productoMediaService.eliminarMedia(p.getImagePublicId(), MediaTipo.IMAGEN);
            if (p.getVideoPublicId() != null && !p.getVideoPublicId().isBlank()) productoMediaService.eliminarMedia(p.getVideoPublicId(), MediaTipo.VIDEO);

            productoRepository.delete(p);
        }
    }

    public Producto addProducto(Producto p, MultipartFile imagen, MultipartFile video) throws IOException {
        if (p.getNombre() == null || p.getNombre().isBlank() ||
                p.getDescripcion() == null || p.getDescripcion().isBlank() ||
                p.getAward() == null || p.getAward().isBlank() ||
                p.getPrecio() == null || p.getPrecio().compareTo(BigDecimal.ZERO) < 0 ||
                p.getStock() == null || p.getStock() < 0 ||
                p.getMarca() == null || p.getMarca().getId() == null ||
                p.getCategoria() == null || p.getCategoria().getId() == null ||
                imagen == null || imagen.isEmpty()
        ) {
            throw new IllegalArgumentException("Faltan campos obligatorios o hay valores invalidos para crear el producto");
        }


        Integer marcaId = p.getMarca().getId();
        Integer categoriaId = p.getCategoria().getId();


        Marca marca = marcaRepository
                .findById(marcaId)
                .orElseThrow(() -> new RuntimeException("El producto con marca id [" + marcaId + "] no existe."));
        Categoria categoria = categoriaRepository
                .findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("El producto con categoria id [" + categoriaId + "] no existe."));

        if (!imagen.isEmpty()) {
            MediaResponse archivoSubido = productoMediaService.agregarMedia(imagen);
            p.setImage_url(archivoSubido.url());
            p.setImagePublicId(archivoSubido.public_id());
        }

        if (video != null && !video.isEmpty()) {
            MediaResponse archivoSubido = productoMediaService.agregarMedia(video);
            p.setVideo_url(archivoSubido.url());
            p.setVideoPublicId(archivoSubido.public_id());
        }

        p.setCategoria(categoria);
        p.setMarca(marca);

        return productoRepository.save(p);
    }

    public Producto update(Integer id, Producto producto, MultipartFile imagen, MultipartFile video) throws IOException {

        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El producto con la id [" + id + "] no existe."));

        //  Validar datos y entidades relacionadas antes de tocar archivos externos
        Marca nuevaMarca = null;
        Categoria nuevaCategoria = null;

        if (producto != null) {
            if (producto.getPrecio() != null && producto.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("El precio no puede ser negativo");
            }
            if (producto.getStock() != null && producto.getStock() < 0) {
                throw new IllegalArgumentException("El stock no puede ser negativo");
            }
            if (producto.getMarca() != null && producto.getMarca().getId() != null) {
                Integer marcaId = producto.getMarca().getId();
                nuevaMarca = marcaRepository.findById(marcaId)
                        .orElseThrow(() -> new RuntimeException("El producto con marca id [" + marcaId + "] no existe."));
            }
            if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {
                Integer categoriaId = producto.getCategoria().getId();
                nuevaCategoria = categoriaRepository.findById(categoriaId)
                        .orElseThrow(() -> new RuntimeException("El producto con categoria id [" + categoriaId + "] no existe."));
            }
        }

        // Actualizar imagen si se envia una nueva
        if (imagen != null && !imagen.isEmpty()){
            String oldImagePublicId = p.getImagePublicId();

            MediaResponse archivoEditado = productoMediaService.agregarMedia(imagen);
            p.setImage_url(archivoEditado.url());
            p.setImagePublicId(archivoEditado.public_id());

            if (oldImagePublicId != null && !oldImagePublicId.isBlank()) productoMediaService.eliminarMedia(oldImagePublicId, MediaTipo.IMAGEN);
        }

        if (video != null && !video.isEmpty()) {
            String oldVideoPublicId = p.getVideoPublicId();

            MediaResponse archivoEditado = productoMediaService.agregarMedia(video);
            p.setVideo_url(archivoEditado.url());
            p.setVideoPublicId(archivoEditado.public_id());

            if (oldVideoPublicId != null && !oldVideoPublicId.isBlank()) productoMediaService.eliminarMedia(oldVideoPublicId, MediaTipo.VIDEO);
        }

        // Actualizar campos de texto, numéricos y relaciones
        if (producto != null) {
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
            if (nuevaMarca != null) {
                p.setMarca(nuevaMarca);
            }
            if (nuevaCategoria != null) {
                p.setCategoria(nuevaCategoria);
            }
        }

        return productoRepository.save(p);
    }
}
