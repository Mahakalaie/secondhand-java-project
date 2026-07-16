package com.example.secondhand.dto.favorite;

import jakarta.validation.constraints.NotNull;

public class FavoriteRequest {

    @NotNull(message = "Advertisement can't be empty")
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
