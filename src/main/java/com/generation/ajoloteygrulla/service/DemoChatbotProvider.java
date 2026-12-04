package com.generation.ajoloteygrulla.service;

import org.springframework.stereotype.Component;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

import java.util.List;
import java.util.Map;

@Component
@ConditionalOnProperty(
        name = "chatbot.provider",
        havingValue = "demo",
        matchIfMissing = true
)
public class DemoChatbotProvider implements ChatbotProvider {

    @Override
    public String generateResponse(
            List<Map<String, String>> historial,
            String catalogo
    ) {

        String mensaje = historial.get(historial.size() - 1).get("content");

        return "¡Hola! Soy el asistente de Ajolote y Grulla. "
                + "Recibí tu mensaje: " + mensaje;
    }
}
