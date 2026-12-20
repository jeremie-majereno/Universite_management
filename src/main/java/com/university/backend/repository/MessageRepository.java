package com.university.backend.repository;

import com.university.backend.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {
    // Broadcast messages (recipient is null) + messages sent to/from this user
    @Query("""
        SELECT m FROM Message m
        WHERE m.classGroup.id = :classGroupId
        AND (m.recipient IS NULL OR m.sender.id = :userId OR m.recipient.id = :userId)
        ORDER BY m.timestamp ASC
    """)
    List<Message> findByClassGroupIdAndUserId(UUID classGroupId, UUID userId);

    List<Message> findByClassGroupIdOrderByTimestampAsc(UUID classGroupId);
}
