package com.generation.ajoloteygrulla.repository;

import com.generation.ajoloteygrulla.model.Categoria;
import com.generation.ajoloteygrulla.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MarcaRepository extends JpaRepository<Marca, Integer> {

    boolean existsByNombre(String nombre);

    Optional<Categoria> findByNombre(String nombre);

    List<Categoria> findByNombreContaining(String nombre);

    Optional<Marca> findByNombreIgnoreCase(String nombre);

    List<Categoria> findAllByOrderByNombreAsc();
}
