package com.generation.ajoloteygrulla.repository;

import com.generation.ajoloteygrulla.model.Detalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DetalleRepository extends JpaRepository<Detalle, Integer> {

    boolean existsByDetalle(String detalle);

    Optional<Detalle> findByDetalle(String detalle);

    List<Detalle> findByDetalleContaining(String detalle);

    List<Detalle> findAllByOrderByDetalleAsc();
}
