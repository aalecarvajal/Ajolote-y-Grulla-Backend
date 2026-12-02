package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Caracteristica;
import com.generation.ajoloteygrulla.repository.CaracteristicaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CaracteristicaService {

    private final CaracteristicaRepository caracteristicaRepository;

    public CaracteristicaService(CaracteristicaRepository caracteristicaRepository){
        this.caracteristicaRepository = caracteristicaRepository;
    }

    // Obtener todas las caracteristicas
    public List<Caracteristica> obtenerCaracteristicas(){
        return caracteristicaRepository.findAll();
    }

    // Obtener una caracteristica por ID
    public Caracteristica obtenerCaracteristicaPorId(Integer id){
        return caracteristicaRepository.findById(id).orElseThrow(() -> new RuntimeException(
                "Caracteristica no encontrada con ID " + id
        ));
    }

    // Crear una caracteristica
    public Caracteristica crearCaracteristica(Caracteristica caracteristica){

        if(caracteristicaRepository.existsByNombre(caracteristica.getNombre())){
            throw new IllegalArgumentException("La caracteristica ya existe");
        }

        caracteristica.setId(null);

        return caracteristicaRepository.save(caracteristica);
    }

    // Actualizar una caracteristica
    @Transactional
    public Caracteristica actualizarCaracteristica(Integer id, Caracteristica caracteristica){

        Caracteristica caracteristicaExistente = obtenerCaracteristicaPorId(id);

        if (!caracteristicaExistente.getNombre().equals(caracteristica.getNombre())
                && caracteristicaRepository.existsByNombre(caracteristica.getNombre())) {
            throw new RuntimeException("El nombre de la caracteristica ya existe");
        }

        caracteristicaExistente.setNombre(caracteristica.getNombre());

        return caracteristicaRepository.save(caracteristicaExistente);
    }

    // Eliminar una caracteristica
    @Transactional
    public void eliminarCaracteristica(Integer id) {

        Caracteristica caracteristica = obtenerCaracteristicaPorId(id);

        caracteristicaRepository.delete(caracteristica);
    }
}
