package com.generation.ajoloteygrulla.repository;

import com.generation.ajoloteygrulla.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    boolean existsByNombre(String nombre);

    Optional<Categoria> findByNombre(String nombre);

    List<Categoria> findByNombreContaining(String nombre);

    Optional<Categoria> findByNombreIgnoreCase(String nombre);

    List<Categoria> findAllByOrderByNombreAsc();
}
