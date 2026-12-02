package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.MetodoPago;
import com.generation.ajoloteygrulla.repository.MetodoPagoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MetodoPagoService {

    private final MetodoPagoRepository metodoPagoRepository;

    public MetodoPagoService(MetodoPagoRepository metodoPagoRepository) {
        this.metodoPagoRepository = metodoPagoRepository;
    }

    // Obtener todos los métodos de pago
    public List<MetodoPago> obtenerMetodosPago() {
        return metodoPagoRepository.findAll();
    }

    // Buscar un método de pago por ID
    public MetodoPago obtenerMetodoPagoPorId(Integer id) {
        return metodoPagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Método de pago no encontrado con ID: " + id));
    }

    // Crear un método de pago
    @Transactional
    public MetodoPago crearMetodoPago(MetodoPago metodoPago) {
        String nombreLimpio = validarYLimpiarNombre(metodoPago);

        if (metodoPagoRepository.findByNombre(nombreLimpio).isPresent()) {
            throw new RuntimeException("El método de pago ya existe");
        }

        MetodoPago nuevoMetodo = new MetodoPago(nombreLimpio);
        return metodoPagoRepository.save(nuevoMetodo);
    }

    // Actualizar un método de pago
    @Transactional
    public MetodoPago actualizarMetodoPago(Integer id, MetodoPago metodoPago) {
        MetodoPago metodoExistente = obtenerMetodoPagoPorId(id);
        String nombreLimpio = validarYLimpiarNombre(metodoPago);

        if (!metodoExistente.getNombre().equalsIgnoreCase(nombreLimpio)
                && metodoPagoRepository.findByNombre(nombreLimpio).isPresent()) {
            throw new RuntimeException("El nombre del método de pago ya existe");
        }

        metodoExistente.setNombre(nombreLimpio);
        return metodoPagoRepository.save(metodoExistente);
    }

    // Eliminar un método de pago
    @Transactional
    public void eliminarMetodoPago(Integer id) {
        MetodoPago metodoPago = obtenerMetodoPagoPorId(id);
        metodoPagoRepository.delete(metodoPago);
    }

    // Validación centralizada del campo nombre
    private String validarYLimpiarNombre(MetodoPago metodoPago) {
        if (metodoPago == null || metodoPago.getNombre() == null || metodoPago.getNombre().isBlank()) {
            throw new RuntimeException("El nombre del método de pago es obligatorio");
        }

        String nombreLimpio = metodoPago.getNombre().trim();

        if (nombreLimpio.length() > 100) {
            throw new RuntimeException("El nombre del método de pago no puede exceder los 100 caracteres");
        }

        return nombreLimpio;
    }
}