package com.example.secondhand.repository;

import com.example.secondhand.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository  extends JpaRepository<Conversation, Integer> {

    boolean existsBySellerIdAndBuyerIdAndAdvertisementId(Integer sellerId, Integer buyerId,
                                                         Integer advertisementId);

    Optional<Conversation> findBySellerIdAndBuyerIdAndAdvertisementId(Integer sellerId, Integer buyerId,
                                                                      Integer advertisementId);
    Optional<Conversation> findByBuyerIdAndAdvertisementId(Integer buyerId, Integer advertisementId);

    List<Conversation> findAllByAdvertisementId(Integer advertisementId);
    List<Conversation> findAllBySellerIdOrBuyerIdOrderByLastMessageAtDesc(Integer sellerId, Integer buyerId);
}
