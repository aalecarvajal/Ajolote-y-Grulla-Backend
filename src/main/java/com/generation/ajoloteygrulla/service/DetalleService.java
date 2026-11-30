package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Detalle;
import com.generation.ajoloteygrulla.repository.DetalleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleService {

    private final DetalleRepository detalleRepository;

    public DetalleService(DetalleRepository detalleRepository){
        this.detalleRepository = detalleRepository;
    }

    // Obtener todos los detalles
    public List<Detalle> obtenerDetalles(){
        return detalleRepository.findAll();
    }

    // Obtener un detalle por ID
    public Detalle obtenerDetallePorId(Integer id){
        return detalleRepository.findById(id).orElseThrow(() -> new RuntimeException(
                "Detalle no encontrado con ID " + id
        ));
    }

    // Crear un detalle
    public Detalle crearDetalle(Detalle detalle){

        if(detalleRepository.existsByDetalle(detalle.getDetalle())){
            throw new RuntimeException("El detalle ya existe");
        }

        detalle.setId(null);

        return detalleRepository.save(detalle);
    }

    // Actualizar un detalle
    @Transactional
    public Detalle actualizarDetalle(Integer id, Detalle detalle){

        Detalle detalleExistente = obtenerDetallePorId(id);

        if (!detalleExistente.getDetalle().equals(detalle.getDetalle())
                && detalleRepository.existsByDetalle(detalle.getDetalle())) {
            throw new RuntimeException("El detalle ya existe");
        }

        detalleExistente.setDetalle(detalle.getDetalle());

        return detalleRepository.save(detalleExistente);
    }

    // Eliminar un detalle
    @Transactional
    public void eliminarDetalle(Integer id) {

        Detalle detalle = obtenerDetallePorId(id);

        detalleRepository.delete(detalle);
    }
}
