package com.example.secondhand.entity;

import java.time.LocalDateTime;

public class Conversation {
    private Integer id;
    private User seller;
    private User buyer;
    private Advertisement advertisement;
    private LocalDateTime createdAt;
    private LocalDateTime lastMessageAt;

    public Conversation(User seller, User buyer, Advertisement advertisement) {
        this.seller = seller;
        this.buyer = buyer;
        this.advertisement = advertisement;
        createdAt = LocalDateTime.now();
        lastMessageAt = null;
    }

    public Conversation() {}

    public Integer getId() {
        return id;
    }

    public User getSeller() {
        return seller;
    }

    public User getBuyer() {
        return buyer;
    }

    public Advertisement getAdvertisement() {
        return advertisement;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getLastMessageAt() {
        return lastMessageAt;
    }

    public void setLastMessageAt(LocalDateTime lastMessageAt) {
        this.lastMessageAt = lastMessageAt;
    }
}
