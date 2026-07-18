package com.example.secondhand.service;

import com.example.secondhand.dto.message.ChatMessageRequest;
import com.example.secondhand.dto.message.ChatMessageResponse;
import com.example.secondhand.entity.*;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.ChatMessageRepository;
import com.example.secondhand.repository.ConversationRepository;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ChatMessageService {

    private final ChatMessageRepository chatMessageRepository;
    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;

    public ChatMessageService(ChatMessageRepository chatMessageRepository, ConversationRepository conversationRepository,
                              UserRepository userRepository) {
        this.chatMessageRepository = chatMessageRepository;
        this.conversationRepository = conversationRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public List<ChatMessageResponse> getConversationMessages(Integer conversationId, Integer userId) {
        Optional<User> foundUser = userRepository.findById(userId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (user.getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Your account is not active");
        }
        if (user.getUserRole() == UserRole.ADMIN) {
            throw new NotAllowedException("Admins are not allowed to use chat");
        }

        Optional<Conversation> foundConversation = conversationRepository.findById(conversationId);

        if(foundConversation.isEmpty()) {
            throw new NotFoundException("Conversation not found");
        }

        Conversation conversation = foundConversation.get();

        if(!conversation.getSeller().getId().equals(userId) && !conversation.getBuyer().getId().equals(userId)) {
            throw new NotAllowedException("You are not a participant of this conversation");
        }

        List<ChatMessage> messages = chatMessageRepository.findAllByConversationIdOrderBySentAtAsc(conversationId);
        List<ChatMessageResponse> responses = new ArrayList<>();

        for (ChatMessage message : messages) {
            if (!message.getSender().getId().equals(userId) && !message.isRead()) {
                message.setRead(true);
            }
            responses.add(buildMessageResponse(message, user.getId()));
        }

        return responses;
    }

    @Transactional
    public ChatMessageResponse sendMessage(Integer conversationId, ChatMessageRequest request, Integer senderId) {
        Optional<User> foundSender = userRepository.findById(senderId);

        if (foundSender.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User sender = foundSender.get();

        if (sender.getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Your account is not active");
        }
        if (sender.getUserRole() == UserRole.ADMIN) {
            throw new NotAllowedException("Admins are not allowed to use chat");
        }

        Optional<Conversation> foundConversation = conversationRepository.findById(conversationId);

        if(foundConversation.isEmpty()) {
            throw new NotFoundException("Conversation not found");
        }

        Conversation conversation = foundConversation.get();

        if(!conversation.getSeller().getId().equals(senderId) && !conversation.getBuyer().getId().equals(senderId)) {
            throw new NotAllowedException("You are not a participant of this conversation");
        }

        if (conversation.getSeller().getUserStatus() != UserStatus.ACTIVE ||
                conversation.getBuyer().getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Chat is unavailable because the other account of the conversation is not active");
        }

        if (conversation.getSeller().getId().equals(senderId) && conversation.getBuyer().getId().equals(senderId)) {
            throw new NotAllowedException("You can't send a message to yourself");
        }

        ChatMessage message = new ChatMessage(conversation, sender, request.getContent().trim());
        message = chatMessageRepository.save(message);

        conversation.setLastMessageAt(message.getSentAt());

        return buildMessageResponse(message, senderId);
    }

    private ChatMessageResponse buildMessageResponse(ChatMessage message, Integer userId) {
        return new ChatMessageResponse(message.getId(), message.getConversation().getId(), message.getSender().getId(),
                message.getSender().getUsername(), message.getContent(), message.getSentAt(), message.isRead());
    }
}
