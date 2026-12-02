package com.generation.ajoloteygrulla.dto;

public record CarritoRequestDTO(
        Integer usuarioId,
        Integer productoId,
        Integer cantidad
) {
}