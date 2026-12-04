
package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Producto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ChatbotService {

    private final ChatbotProvider chatbotProvider;
    private final ProductoService productoService;

    public ChatbotService(
            ChatbotProvider chatbotProvider,
            ProductoService productoService
    ) {
        this.chatbotProvider = chatbotProvider;
        this.productoService = productoService;
    }

    public String generateResponse(List<Map<String, String>> historial) {

        List<Producto> productos = productoService.getProductosConDetalles();

        StringBuilder catalogo = new StringBuilder();

        for (Producto producto : productos) {

            catalogo.append("Producto: ")
                    .append(producto.getNombre())
                    .append("\nMarca: ")
                    .append(producto.getMarca().getNombre())
                    .append("\nCategoría: ")
                    .append(producto.getCategoria().getNombre())
                    .append("\nDescripción: ")
                    .append(producto.getDescripcion())
                    .append("\nPrecio: $")
                    .append(producto.getPrecio())
                    .append("\nStock: ")
                    .append(producto.getStock())
                    .append("\n\n");
        }

        return chatbotProvider.generateResponse(historial, catalogo.toString());
    }
}
