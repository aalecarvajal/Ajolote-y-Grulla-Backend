package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.dto.MediaResponse;
import com.generation.ajoloteygrulla.model.*;
import com.generation.ajoloteygrulla.repository.CaracteristicaRepository;
import com.generation.ajoloteygrulla.repository.CategoriaRepository;
import com.generation.ajoloteygrulla.repository.MarcaRepository;
import com.generation.ajoloteygrulla.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMediaService productoMediaService;
    private final CategoriaRepository categoriaRepository;
    private final CaracteristicaRepository caracteristicaRepository;
    private final MarcaRepository marcaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository, MarcaRepository marcaRepository, ProductoMediaService productoMediaService, CaracteristicaRepository caracteristicaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.marcaRepository = marcaRepository;
        this.caracteristicaRepository = caracteristicaRepository;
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
                p.getPrecio() == null || p.getPrecio().compareTo(BigDecimal.ZERO) < 0 ||
                p.getMarca() == null ||
                p.getCategoria() == null ||
                imagen == null || imagen.isEmpty()
        ) {
            throw new IllegalArgumentException("Faltan campos obligatorios o hay valores invalidos para crear el producto");
        }

        if(p.getStock() == null || p.getStock() < 0 ){
            p.setStock(1);
        }

        if (p.getAward() != null && p.getAward().isBlank()) {
            p.setAward(null);
        }

        Marca marca = resolverMarca(p.getMarca());
        Categoria categoria = resolverCategoria(p.getCategoria());
        Set<Caracteristica> caracteristicas = resolverCaracteristicas(p.getCaracteristicas());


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
        if( caracteristicas != null) {
            p.setCaracteristicas(caracteristicas);

        }

        return productoRepository.save(p);
    }

    public Producto update(Integer id, Producto producto, MultipartFile imagen, MultipartFile video) throws IOException {

        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El producto con la id [" + id + "] no existe."));

        //  Validar datos y entidades relacionadas antes de tocar archivos externos
        Marca nuevaMarca = null;
        Categoria nuevaCategoria = null;
        Set<Caracteristica> nuevasCaracteristicas = null;

        if (producto != null) {
            if (producto.getPrecio() != null && producto.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("El precio no puede ser negativo");
            }
            if (producto.getStock() != null && producto.getStock() < 0) {
                throw new IllegalArgumentException("El stock no puede ser negativo");
            }
            if (producto.getMarca() != null) {
                nuevaMarca = resolverMarca(producto.getMarca());
            }
            if (producto.getCategoria() != null) {
                nuevaCategoria = resolverCategoria(producto.getCategoria());
            }
            if (producto.getCaracteristicas() != null) {
                nuevasCaracteristicas = resolverCaracteristicas(producto.getCaracteristicas());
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
            if (producto.getAward() != null) {
                p.setAward(producto.getAward().isBlank() ? null : producto.getAward().trim());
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
            if (nuevasCaracteristicas != null) {
                p.setCaracteristicas(nuevasCaracteristicas);
            }
        }

        return productoRepository.save(p);
    }


    private Marca resolverMarca(Marca marcaInput) {
        if (marcaInput.getId() != null) {
            return marcaRepository.findById(marcaInput.getId())
                    .orElseThrow(() -> new RuntimeException("La marca con id [" + marcaInput.getId() + "] no existe."));
        }
        if (marcaInput.getNombre() != null && !marcaInput.getNombre().isBlank()) {
            String nombreLimpio = marcaInput.getNombre().trim();
            return marcaRepository.findByNombreIgnoreCase(nombreLimpio)
                    .orElseGet(() -> {
                        Marca nueva = new Marca();
                        nueva.setNombre(nombreLimpio);
                        return marcaRepository.save(nueva);
                    });
        }
        throw new IllegalArgumentException("La marca es obligatoria.");
    }

    private Categoria resolverCategoria(Categoria catInput) {
        if (catInput.getId() != null) {
            return categoriaRepository.findById(catInput.getId())
                    .orElseThrow(() -> new RuntimeException("La categoría con id [" + catInput.getId() + "] no existe."));
        }
        if (catInput.getNombre() != null && !catInput.getNombre().isBlank()) {
            String nombreLimpio = catInput.getNombre().trim();
            return categoriaRepository.findByNombreIgnoreCase(nombreLimpio)
                    .orElseThrow(() -> new RuntimeException("La categoría [" + nombreLimpio + "] no existe."));
        }
        throw new IllegalArgumentException("La categoría es obligatoria.");
    }

    private Set<Caracteristica> resolverCaracteristicas(Set<Caracteristica> carInput) {
        if (carInput == null) return null;

        List<String> nombres = carInput.stream()
                .map(Caracteristica::getNombre)
                .filter(n -> n != null && !n.isBlank())
                .toList();

        if (nombres.isEmpty()) {
            return new LinkedHashSet<>();
        }

        return new LinkedHashSet<>(caracteristicaRepository.findByNombreIn(nombres));
    }
}
