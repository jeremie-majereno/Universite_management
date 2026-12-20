package com.university.backend.mapper;

import com.university.backend.dto.message.MessageDTO;
import com.university.backend.entity.Message;
import org.springframework.stereotype.Component;

@Component
public class MessageMapper {

    public MessageDTO toDTO(Message m) {
        MessageDTO dto = new MessageDTO();
        dto.setId(m.getId());
        dto.setClassGroupId(m.getClassGroup().getId());
        dto.setSenderId(m.getSender().getId());
        dto.setSenderName(m.getSender().getName());
        dto.setSenderRole(m.getSender().getRole());
        if (m.getRecipient() != null) {
            dto.setRecipientId(m.getRecipient().getId());
            dto.setRecipientName(m.getRecipient().getName());
        }
        dto.setText(m.getText());
        dto.setTimestamp(m.getTimestamp());
        return dto;
    }
}
