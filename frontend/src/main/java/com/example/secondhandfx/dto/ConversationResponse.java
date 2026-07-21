package com.example.secondhandfx.dto;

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
    private String createdAt;
    private String lastMessageAt;
    private String lastMessageContent;
    private long unreadCount;

    public ConversationResponse() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getAdvertisementId() {
        return advertisementId;
    }

    public String getAdvertisementTitle() {
        return advertisementTitle;
    }

    public Integer getSellerId() {
        return sellerId;
    }

    public String getSellerUsername() {
        return sellerUsername;
    }

    public Integer getBuyerId() {
        return buyerId;
    }

    public String getBuyerUsername() {
        return buyerUsername;
    }

    public Integer getCounterpartId() {
        return counterpartId;
    }

    public String getCounterpartUsername() {
        return counterpartUsername;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getLastMessageAt() {
        return lastMessageAt;
    }

    public String getLastMessageContent() {
        return lastMessageContent;
    }

    public long getUnreadCount() {
        return unreadCount;
    }

    @Override
    public String toString() {
        String lastMessage = lastMessageContent;

        if (lastMessage == null || lastMessage.isBlank()) {
            lastMessage = "No messages yet";
        }

        return counterpartUsername + " | " + advertisementTitle + " | " + lastMessage + " | Unread: " + unreadCount;
    }
}