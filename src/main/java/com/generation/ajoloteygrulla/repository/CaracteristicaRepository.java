package com.generation.ajoloteygrulla.repository;

import com.generation.ajoloteygrulla.model.Caracteristica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CaracteristicaRepository extends JpaRepository<Caracteristica, Integer> {

    boolean existsByNombre(String nombre);

    Optional<Caracteristica> findByNombre(String nombre);

    Set<Caracteristica> findByNombreIn(Collection<String> nombres);

    List<Caracteristica> findByNombreContaining(String nombre);

    List<Caracteristica> findAllByOrderByNombreAsc();
}
