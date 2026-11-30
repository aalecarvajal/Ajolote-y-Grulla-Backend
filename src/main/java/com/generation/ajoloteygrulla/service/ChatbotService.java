
package com.generation.ajoloteygrulla.service;

import org.springframework.stereotype.Service;

@Service
public class ChatbotService {

    private final ChatbotProvider chatbotProvider;

    public ChatbotService(ChatbotProvider chatbotProvider) {
        this.chatbotProvider = chatbotProvider;
    }

    public String generateResponse(String mensaje) {
        return chatbotProvider.generateResponse(mensaje);
    }
}
