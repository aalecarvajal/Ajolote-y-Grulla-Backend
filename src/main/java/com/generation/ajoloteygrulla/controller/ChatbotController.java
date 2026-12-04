package com.generation.ajoloteygrulla.controller;

import com.generation.ajoloteygrulla.service.ChatbotService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/api/chat")
public class ChatbotController {

    private final ChatbotService chatbotService;

    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @PostMapping
    public Map<String, String> chat(
            @RequestBody Map<String, List<Map<String, String>>> request) {

        List<Map<String, String>> historial = request.get("history");

        return Map.of(
                "reply", chatbotService.generateResponse(historial)
        );
    }
}
