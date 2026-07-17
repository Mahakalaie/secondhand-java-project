package com.example.secondhand.dto.rating;

public class SellerRatingSummaryResponse {

    private Integer sellerId;
    private String sellerUsername;
    private double averageRate;
    private long ratingCount;

    public SellerRatingSummaryResponse() {
    }

    public SellerRatingSummaryResponse(Integer sellerId, String sellerUsername, double averageRate, long ratingCount) {
        this.sellerId = sellerId;
        this.sellerUsername = sellerUsername;
        this.averageRate = averageRate;
        this.ratingCount = ratingCount;
    }

    public Integer getSellerId() {
        return sellerId;
    }

    public String getSellerUsername() {
        return sellerUsername;
    }

    public double getAverageRate() {
        return averageRate;
    }

    public long getRatingCount() {
        return ratingCount;
    }
}