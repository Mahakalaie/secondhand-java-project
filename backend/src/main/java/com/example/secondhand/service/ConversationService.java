package com.example.secondhand.service;

import com.example.secondhand.dto.conversation.ConversationCreateRequest;
import com.example.secondhand.dto.conversation.ConversationResponse;
import com.example.secondhand.entity.*;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.AdvertisementRepository;
import com.example.secondhand.repository.ChatMessageRepository;
import com.example.secondhand.repository.ConversationRepository;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ConversationService {

    private final ConversationRepository conversationRepository;
    private final ChatMessageRepository chatMessageRepository;
    private final AdvertisementRepository advertisementRepository;
    private final UserRepository userRepository;

    public ConversationService(ConversationRepository conversationRepository, ChatMessageRepository chatMessageRepository,
                               AdvertisementRepository advertisementRepository, UserRepository userRepository) {
        this.conversationRepository = conversationRepository;
        this.chatMessageRepository = chatMessageRepository;
        this.advertisementRepository = advertisementRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ConversationResponse startConversation(ConversationCreateRequest request, Integer buyerId) {
        Optional<User> foundBuyer = userRepository.findById(buyerId);

        if (foundBuyer.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User buyer = foundBuyer.get();

        if (UserStatus.ACTIVE != buyer.getUserStatus()) {
            throw new NotAllowedException("Can't start or continue conversation because account is not active");
        }

        if (UserRole.ADMIN == buyer.getUserRole()) {
            throw new NotAllowedException("Admins can't start conversations");
        }

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(request.getAdvertisementId());
        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();
        if (advertisement.getAdStatus() != AdStatus.ACTIVE) {
            throw new NotAllowedException("You can only start a conversation for an active advertisement");
        }

        User seller = advertisement.getOwner();

        if (UserStatus.ACTIVE != seller.getUserStatus()) {
            throw new NotAllowedException("Can't start or continue conversation because account is not active");
        }

        if (seller.getId().equals(buyerId)) {
            throw new NotAllowedException("You can't start a conversation for your own advertisement");
        }

        Optional<Conversation> foundConversation = conversationRepository.findBySellerIdAndBuyerIdAndAdvertisementId(
                seller.getId(), buyer.getId(), advertisement.getId());

        Conversation conversation;
        if (foundConversation.isPresent()) {
            conversation = foundConversation.get();
        } else {
            conversation = new Conversation(seller, buyer, advertisement);
            conversationRepository.save(conversation);
        }

        return buildConversationResponse(conversation, buyerId);
    }

    @Transactional(readOnly = true)
    public List<ConversationResponse> getUserConversations(Integer userId) {
        Optional<User> foundUser = userRepository.findById(userId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (UserStatus.ACTIVE != user.getUserStatus()) {
            throw new NotAllowedException("Can't view conversations because your account is not active");
        }

        if(UserRole.ADMIN == user.getUserRole()) {
            throw new NotAllowedException("Admins can't view conversations");
        }

        List<Conversation> conversations = conversationRepository.findAllBySellerIdOrBuyerIdOrderByLastMessageAtDesc(userId, userId);

        List<ConversationResponse> responses = new ArrayList<>();
        for (Conversation conversation : conversations) {
            responses.add(buildConversationResponse(conversation, userId));
        }

        return responses;
    }

    private ConversationResponse buildConversationResponse(Conversation conversation, Integer currentUserId) {
        Advertisement advertisement = conversation.getAdvertisement();
        User seller = conversation.getSeller();
        User buyer = conversation.getBuyer();

        User counterpart = buyer.getId().equals(currentUserId) ? seller : buyer;

        Optional<ChatMessage> lastMessageOptional = chatMessageRepository.findTopByConversationIdOrderBySentAtDesc(conversation.getId());

        LocalDateTime lastMessageAt = null;
        String lastMessageContent = null;

        if (lastMessageOptional.isPresent()) {
            ChatMessage lastMessage = lastMessageOptional.get();
            lastMessageContent = lastMessage.getContent();
            lastMessageAt = lastMessage.getSentAt();
        }

        long unreadCount = chatMessageRepository.countByConversationIdAndIsReadFalseAndSenderIdNot(conversation.getId(), currentUserId);

        return new ConversationResponse(conversation.getId(), advertisement.getId(), advertisement.getTitle(), seller.getId(),
                seller.getUsername(), buyer.getId(), buyer.getUsername(), counterpart.getId(), counterpart.getUsername(),
                conversation.getCreatedAt(), lastMessageAt, lastMessageContent, unreadCount);
    }
}
