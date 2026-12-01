package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.EstadoPedido;
import com.generation.ajoloteygrulla.repository.EstadoPedidoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstadoPedidoService {

    private final EstadoPedidoRepository estadoPedidoRepository;

    public EstadoPedidoService(EstadoPedidoRepository estadoPedidoRepository){
        this.estadoPedidoRepository = estadoPedidoRepository;
    }

    // Obtener todos los estados de pedido
    public List<EstadoPedido> obtenerEstadosPedido(){
        return estadoPedidoRepository.findAll();
    }

    // Obtener un estado de pedido por ID
    public EstadoPedido obtenerEstadoPedidoPorId(Integer id){
        return estadoPedidoRepository.findById(id).orElseThrow(() -> new RuntimeException(
                "Estado de pedido no encontrado con ID " + id
        ));
    }

    // Crear un estado de pedido
    public EstadoPedido crearEstadoPedido(EstadoPedido estadoPedido){

        if(estadoPedidoRepository.findByNombre(estadoPedido.getNombre()).isPresent()){
            throw new RuntimeException("El estado de pedido ya existe");
        }

        // Se crea una nueva instancia para garantizar que el ID lo genere la base de datos
        return estadoPedidoRepository.save(new EstadoPedido(estadoPedido.getNombre()));
    }

    // Actualizar un estado de pedido
    @Transactional
    public EstadoPedido actualizarEstadoPedido(Integer id, EstadoPedido estadoPedido){

        EstadoPedido estadoExistente = obtenerEstadoPedidoPorId(id);

        if (!estadoExistente.getNombre().equals(estadoPedido.getNombre())
                && estadoPedidoRepository.findByNombre(estadoPedido.getNombre()).isPresent()) {
            throw new RuntimeException("El nombre del estado de pedido ya existe");
        }

        estadoExistente.setNombre(estadoPedido.getNombre());

        return estadoPedidoRepository.save(estadoExistente);
    }

    // Eliminar un estado de pedido
    @Transactional
    public void eliminarEstadoPedido(Integer id) {

        EstadoPedido estadoPedido = obtenerEstadoPedidoPorId(id);

        estadoPedidoRepository.delete(estadoPedido);
    }
}
