package com.generation.ajoloteygrulla.repository;

import com.generation.ajoloteygrulla.model.Producto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    @Override
    @EntityGraph(attributePaths = {"categoria", "marca", "caracteristicas", "detalle"})
    List<Producto> findAll();

    List<Producto> findByCategoriaId(Integer categoriaId);

    List<Producto> findByMarcaId(Integer marcaId);

    List<Producto> findByCategoriaIdAndMarcaId(Integer categoriaId, Integer marcaId);

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    @EntityGraph(attributePaths = {"marca", "categoria"})
    @Query("SELECT p FROM Producto p")
    List<Producto> findAllWithDetails();
}
