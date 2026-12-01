package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Marca;
import com.generation.ajoloteygrulla.repository.MarcaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    public List<Marca> getMarca () {
        return marcaRepository.findAll();
    }

    public Marca getMarca (Integer id) {
        return marcaRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("La marca con la id [" + id + "] no existe."));
    }

    public Marca addMarca (Marca marca) {
        if (marca.getNombre() == null || marca.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la marca es obligatorio");
        }

        if ( marcaRepository.existsByNombre(marca.getNombre())) {
            throw new IllegalArgumentException("La caracteristica ya existe");
        }

        marca.setId(null);

        return marcaRepository.save(marca);
    }

    @Transactional
    public Marca updateMarca (Integer id, Marca marca) {
        Marca marcaExistente = marcaRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("La marca con la id [" + id + "] no existe."));

        if (marcaExistente.getNombre().equals(marca.getNombre())
                && marcaRepository.existsByNombre(marca.getNombre()) ) {
            throw new IllegalArgumentException("La marca con nombre [" + marca.getNombre() + "] ya existe");
        }

        marcaExistente.setNombre(marca.getNombre());

        return marcaRepository.save(marcaExistente);
    }

    @Transactional
    public void deleteMarca (Integer id) {
        marcaRepository.findById(id).ifPresent(marcaRepository::delete);

    }
}
