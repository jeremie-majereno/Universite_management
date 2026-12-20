package com.university.backend.controller;

import com.university.backend.dto.message.MessageDTO;
import com.university.backend.dto.message.SendMessageRequest;
import com.university.backend.security.UserDetailsImpl;
import com.university.backend.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    // REST: load message history
    @GetMapping("/{classGroupId}")
    public ResponseEntity<List<MessageDTO>> getMessages(
            @PathVariable UUID classGroupId,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(messageService.getMessages(classGroupId, userDetails.getId()));
    }

    // REST: send a message (also broadcasts via WebSocket internally)
    @PostMapping
    public ResponseEntity<MessageDTO> sendMessage(
            @Valid @RequestBody SendMessageRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(messageService.sendMessage(request, userDetails.getUsername()));
    }

    // WebSocket: send via STOMP at /app/chat
    @MessageMapping("/chat")
    public void handleWebSocketMessage(@Payload SendMessageRequest request, Principal principal) {
        messageService.sendMessage(request, principal.getName());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable UUID id) {
        messageService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }
}
