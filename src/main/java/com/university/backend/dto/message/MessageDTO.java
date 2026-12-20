package com.university.backend.dto.message;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class MessageDTO {
    private UUID id;
    private UUID classGroupId;
    private UUID senderId;
    private String senderName;
    private String senderRole;
    private UUID recipientId;
    private String recipientName;
    private String text;
    private LocalDateTime timestamp;
}
