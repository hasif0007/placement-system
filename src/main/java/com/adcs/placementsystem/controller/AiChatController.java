package com.adcs.placementsystem.controller;

import com.adcs.placementsystem.service.AiChatService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/chat")
public class AiChatController {

    private final AiChatService aiChatService;

    public AiChatController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> payload) {
        String userMessage = payload.get("message");
        String aiResponse = aiChatService.getAiResponse(userMessage);
        
        Map<String, String> response = new HashMap<>();
        response.put("response", aiResponse);
        return response;
    }
}
