package com.example.secondhand.dto.conversation;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ConversationCreateRequest {

    @NotNull(message = "Advertisement id can't be empty")
    @Positive(message = "Advertisement id must be positive")
    private Integer advertisementId;

    public ConversationCreateRequest() {
    }

    public ConversationCreateRequest(Integer advertisementId) {
        this.advertisementId = advertisementId;
    }

    public Integer getAdvertisementId() {
        return advertisementId;
    }

    public void setAdvertisementId(Integer advertisementId) {
        this.advertisementId = advertisementId;
    }
}