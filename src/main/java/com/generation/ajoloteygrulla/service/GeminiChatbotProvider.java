package com.generation.ajoloteygrulla.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;




@Component
@ConditionalOnProperty(
        name = "chatbot.provider",
        havingValue = "gemini"
)

public class GeminiChatbotProvider implements ChatbotProvider {

    private final Client client = new Client();
    @Override
    public String generateResponse(String mensaje) {

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3.8-flash",
                        mensaje,
                        null
                );

        return response.text();
    }
}
