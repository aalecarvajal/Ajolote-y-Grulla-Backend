package com.generation.ajoloteygrulla.service;

import java.util.List;
import java.util.Map;

public interface ChatbotProvider {

    String generateResponse(
            List<Map<String, String>> historial,
            String catalogo
    );

}
