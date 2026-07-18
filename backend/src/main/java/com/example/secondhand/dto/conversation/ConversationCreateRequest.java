package com.example.secondhand.dto.conversation;

import jakarta.validation.constraints.NotNull;

public class ConversationCreateRequest {

    @NotNull(message = "Advertisement id can't be empty")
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
