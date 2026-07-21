package com.example.secondhand.dto.favorite;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class FavoriteRequest {

    @NotNull(message = "Advertisement can't be empty")
    @Positive(message = "Advertisement id must be positive")
    private Integer advertisementId;

    public FavoriteRequest() {
    }

    public FavoriteRequest(Integer advertisementId) {
        this.advertisementId = advertisementId;
    }

    public Integer getAdvertisementId() {
        return advertisementId;
    }

    public void setAdvertisementId(Integer advertisementId) {
        this.advertisementId = advertisementId;
    }
}