package com.example.secondhand.dto.conversation;

import java.time.LocalDateTime;

public class ConversationResponse {

    private Integer id;
    private Integer advertisementId;
    private String advertisementTitle;
    private Integer sellerId;
    private String sellerUsername;
    private Integer buyerId;
    private String buyerUsername;
    private Integer counterpartId;
    private String counterpartUsername;
    private LocalDateTime createdAt;
    private LocalDateTime lastMessageAt;
    private String lastMessageContent;
    private long unreadCount;

    public ConversationResponse() {
    }

    public ConversationResponse(Integer id, Integer advertisementId, String advertisementTitle, Integer sellerId,
                                String sellerUsername, Integer buyerId, String buyerUsername, Integer counterpartId,
                                String counterpartUsername, LocalDateTime createdAt, LocalDateTime lastMessageAt,
                                String lastMessageContent, long unreadCount) {
        this.id = id;
        this.advertisementId = advertisementId;
        this.advertisementTitle = advertisementTitle;
        this.sellerId = sellerId;
        this.sellerUsername = sellerUsername;
        this.buyerId = buyerId;
        this.buyerUsername = buyerUsername;
        this.counterpartId = counterpartId;
        this.counterpartUsername = counterpartUsername;
        this.createdAt = createdAt;
        this.lastMessageAt = lastMessageAt;
        this.lastMessageContent = lastMessageContent;
        this.unreadCount = unreadCount;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAdvertisementId() {
        return advertisementId;
    }

    public void setAdvertisementId(Integer advertisementId) {
        this.advertisementId = advertisementId;
    }

    public String getAdvertisementTitle() {
        return advertisementTitle;
    }

    public void setAdvertisementTitle(String advertisementTitle) {
        this.advertisementTitle = advertisementTitle;
    }

    public Integer getSellerId() {
        return sellerId;
    }

    public void setSellerId(Integer sellerId) {
        this.sellerId = sellerId;
    }

    public String getSellerUsername() {
        return sellerUsername;
    }

    public void setSellerUsername(String sellerUsername) {
        this.sellerUsername = sellerUsername;
    }

    public Integer getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(Integer buyerId) {
        this.buyerId = buyerId;
    }

    public String getBuyerUsername() {
        return buyerUsername;
    }

    public void setBuyerUsername(String buyerUsername) {
        this.buyerUsername = buyerUsername;
    }

    public Integer getCounterpartId() {
        return counterpartId;
    }

    public void setCounterpartId(Integer counterpartId) {
        this.counterpartId = counterpartId;
    }

    public String getCounterpartUsername() {
        return counterpartUsername;
    }

    public void setCounterpartUsername(String counterpartUsername) {
        this.counterpartUsername = counterpartUsername;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getLastMessageAt() {
        return lastMessageAt;
    }

    public void setLastMessageAt(LocalDateTime lastMessageAt) {
        this.lastMessageAt = lastMessageAt;
    }

    public String getLastMessageContent() {
        return lastMessageContent;
    }

    public void setLastMessageContent(String lastMessageContent) {
        this.lastMessageContent = lastMessageContent;
    }

    public long getUnreadCount() {
        return unreadCount;
    }

    public void setUnreadCount(long unreadCount) {
        this.unreadCount = unreadCount;
    }
}
