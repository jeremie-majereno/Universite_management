package com.university.backend.service;

import com.university.backend.dto.message.MessageDTO;
import com.university.backend.dto.message.SendMessageRequest;
import com.university.backend.entity.ClassGroup;
import com.university.backend.entity.Message;
import com.university.backend.entity.User;
import com.university.backend.exception.ResourceNotFoundException;
import com.university.backend.mapper.MessageMapper;
import com.university.backend.repository.ClassGroupRepository;
import com.university.backend.repository.MessageRepository;
import com.university.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final ClassGroupRepository classGroupRepository;
    private final UserRepository userRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final MessageMapper mapper;

    public List<MessageDTO> getMessages(UUID classGroupId, UUID userId) {
        return messageRepository.findByClassGroupIdAndUserId(classGroupId, userId)
                .stream().map(mapper::toDTO).collect(Collectors.toList());
    }

    @Transactional
    public MessageDTO sendMessage(SendMessageRequest request, String senderEmail) {
        User sender = userRepository.findByEmail(senderEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", senderEmail));
        ClassGroup classGroup = classGroupRepository.findById(request.getClassGroupId())
                .orElseThrow(() -> new ResourceNotFoundException("ClassGroup", request.getClassGroupId()));

        Message message = new Message();
        message.setClassGroup(classGroup);
        message.setSender(sender);
        message.setText(request.getText());

        if (request.getRecipientId() != null) {
            User recipient = userRepository.findById(request.getRecipientId())
                    .orElseThrow(() -> new ResourceNotFoundException("User", request.getRecipientId()));
            message.setRecipient(recipient);
        }

        MessageDTO dto = mapper.toDTO(messageRepository.save(message));

        // Push via WebSocket
        String destination = "/topic/class/" + classGroup.getId();
        messagingTemplate.convertAndSend(destination, dto);

        return dto;
    }

    @Transactional
    public void deleteMessage(UUID id) {
        if (!messageRepository.existsById(id)) throw new ResourceNotFoundException("Message", id);
        messageRepository.deleteById(id);
    }


}
