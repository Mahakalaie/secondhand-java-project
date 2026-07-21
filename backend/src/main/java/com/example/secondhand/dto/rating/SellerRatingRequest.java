package com.example.secondhand.dto.rating;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class SellerRatingRequest {

    @NotNull(message = "Advertisement id can't be empty")
    @Positive(message = "Advertisement id must be positive")
    private Integer advertisementId;

    @Min(value = 1, message = "Rate must be at least 1")
    @Max(value = 5, message = "Rate must be at most 5")
    private int rate;

    @Size(max = 500, message = "Comment must be at most 500 characters")
    private String comment;

    public SellerRatingRequest() {
    }

    public SellerRatingRequest(Integer advertisementId, int rate, String comment) {
        this.advertisementId = advertisementId;
        this.rate = rate;
        this.comment = comment;
    }

    public Integer getAdvertisementId() {
        return advertisementId;
    }

    public void setAdvertisementId(Integer advertisementId) {
        this.advertisementId = advertisementId;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}