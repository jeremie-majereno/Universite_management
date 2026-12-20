package com.university.backend.service;

import com.university.backend.dto.notification.NotificationDTO;
import com.university.backend.entity.Notification;
import com.university.backend.entity.User;
import com.university.backend.exception.ResourceNotFoundException;
import com.university.backend.repository.NotificationRepository;
import com.university.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public List<NotificationDTO> getNotificationsForUser(UUID userId) {
        return notificationRepository.findByUserIdOrderByTimestampDesc(userId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public long getUnreadCount(UUID userId) {
        return notificationRepository.countByUserIdAndReadFalse(userId);
    }

    @Transactional
    public NotificationDTO markRead(UUID notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", notificationId));
        notification.setRead(true);
        return toDTO(notificationRepository.save(notification));
    }

    @Transactional
    public void markAllRead(UUID userId) {
        notificationRepository.markAllReadByUserId(userId);
    }

    @Transactional
    public NotificationDTO createNotification(UUID userId, Notification.NotificationType type,
                                               String text, String link) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setType(type);
        notification.setText(text);
        notification.setLink(link);
        return toDTO(notificationRepository.save(notification));
    }

    @Transactional
    public void deleteNotification(UUID id) {
        if (!notificationRepository.existsById(id)) throw new ResourceNotFoundException("Notification", id);
        notificationRepository.deleteById(id);
    }

    private NotificationDTO toDTO(Notification n) {
        NotificationDTO dto = new NotificationDTO();
        dto.setId(n.getId());
        dto.setUserId(n.getUser().getId());
        dto.setType(n.getType());
        dto.setText(n.getText());
        dto.setRead(n.isRead());
        dto.setTimestamp(n.getTimestamp());
        dto.setLink(n.getLink());
        return dto;
    }
}
