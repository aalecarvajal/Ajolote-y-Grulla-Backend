package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Carrito;
import com.generation.ajoloteygrulla.repository.CarritoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarritoService {

    private final CarritoRepository carritoRepository;

    // Inyección por constructor (recomendada por Spring)
    @Autowired
    public CarritoService(CarritoRepository carritoRepository) {
        this.carritoRepository = carritoRepository;
    }

    // Obtener todos los registros
    public List<Carrito> obtenerTodos() {
        return carritoRepository.findAll();
    }

    // Buscar un carrito por su ID
    public Optional<Carrito> obtenerPorId(Long id) {
        return carritoRepository.findById(id);
    }

    // Guardar o actualizar en la base de datos
    @Transactional
    public Carrito guardarCarrito(Carrito carrito) {
        return carritoRepository.save(carrito);
    }

    // Eliminar un carrito por ID
    @Transactional
    public void eliminarCarrito(Long id) {
        carritoRepository.deleteById(id);
    }
}