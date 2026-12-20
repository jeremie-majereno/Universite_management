package com.university.backend.dto.chat;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ChatRequest {
    private String message;
    private List<Map<String, String>> history; // [{role: "user"|"assistant", content: "..."}]
    private String contextText;                 // Pre-built plain-text context from frontend
}
