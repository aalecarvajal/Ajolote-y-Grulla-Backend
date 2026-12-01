package com.generation.ajoloteygrulla.repository;

import com.generation.ajoloteygrulla.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CarritoRepository
        extends JpaRepository<Carrito, Integer> {

    List<Carrito> findByUsuario_Id(Integer usuarioId);

    Optional<Carrito> findByUsuario_IdAndProducto_Id(
            Integer usuarioId,
            Integer productoId
    );

    Optional<Carrito> findByIdAndUsuario_Id(
            Integer id,
            Integer usuarioId
    );

    void deleteByUsuario_Id(Integer usuarioId);
}