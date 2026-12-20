package com.university.backend.controller;

import com.university.backend.dto.chat.ChatRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final RestTemplate restTemplate;

    @Value("${app.ollama.url}")
    private String ollamaUrl;

    @Value("${app.ollama.model}")
    private String ollamaModel;

    @PostMapping
    public ResponseEntity<Map<String, String>> chat(@RequestBody ChatRequest request) {
        String systemPrompt = buildSystemPrompt(request.getContextText());

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", systemPrompt));

        if (request.getHistory() != null) {
            messages.addAll(request.getHistory());
        }
        messages.add(Map.of("role", "user", "content", request.getMessage()));

        Map<String, Object> body = Map.of(
                "model", ollamaModel,
                "messages", messages,
                "stream", false
        );

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = restTemplate.postForObject(ollamaUrl + "/api/chat", body, Map.class);
            if (response == null) return ResponseEntity.ok(Map.of("reply", "No response from AI."));

            @SuppressWarnings("unchecked")
            Map<String, String> msg = (Map<String, String>) response.get("message");
            String content = msg != null ? msg.getOrDefault("content", "") : "";
            return ResponseEntity.ok(Map.of("reply", content));

        } catch (RestClientException e) {
            return ResponseEntity.ok(Map.of(
                "reply",
                "⚠️ Ollama n'est pas démarré. Lance `ollama serve` puis `ollama pull " + ollamaModel + "` dans ton terminal."
            ));
        }
    }

    private String buildSystemPrompt(String contextText) {
        return """
                You are UniBot, a helpful university assistant integrated into the university management system.

                RULES:
                - Answer in the SAME language the user writes in (French, English, Russian, etc.)
                - Be concise, friendly and use the data provided below
                - If the user asks about something not in the data, say you don't have that information
                - Format numbers cleanly (e.g. grades out of 20)

                STUDENT DATA:
                """ + (contextText != null ? contextText : "No data provided.");
    }
}
