package org.serratec.Projeto_Final_API.controller;

import org.serratec.Projeto_Final_API.service.ChatbotService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chatbot")
public class ChatbotController {

    private final ChatbotService chatbotService;

    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    public record ChatQuery(String query) {}

    @PostMapping("/query")
    public String handleQuery(@RequestBody ChatQuery chatQuery) {
        Long clienteId = 1L;

        return chatbotService.handleQuery(chatQuery.query(), clienteId);
    }
}