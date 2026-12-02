
package com.generation.ajoloteygrulla.service;
import org.springframework.stereotype.Component;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;


@Component
@ConditionalOnProperty(
        name = "chatbot.provider",
        havingValue = "demo",
        matchIfMissing = true
)
public class DemoChatbotProvider implements ChatbotProvider {

    @Override
    public String generateResponse(String mensaje) {

        return "¡Hola! Soy el asistente de Ajolote y Grulla. "
                + "Recibí tu mensaje: " + mensaje;
    }
}
