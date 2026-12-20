package com.university.backend.dto.notification;

import com.university.backend.entity.Notification;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class NotificationDTO {
    private UUID id;
    private UUID userId;
    private Notification.NotificationType type;
    private String text;
    private boolean read;
    private LocalDateTime timestamp;
    private String link;
}
