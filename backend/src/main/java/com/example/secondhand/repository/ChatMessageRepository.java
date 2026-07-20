package com.example.secondhand.repository;

import com.example.secondhand.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Integer> {

    List<ChatMessage> findAllByConversationIdOrderBySentAtAsc(Integer conversationId);

    Optional<ChatMessage> findTopByConversationIdOrderBySentAtDesc(Integer conversationId);

    long countByConversationIdAndIsReadFalseAndSenderIdNot(Integer conversationId, Integer senderId);

    void deleteAllByConversationId(Integer conversationId);
}
