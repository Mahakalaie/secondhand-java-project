package com.example.secondhandfx.dto;

public class SellerRatingSummaryResponse {

    private Integer sellerId;
    private String sellerUsername;
    private double averageRate;
    private long ratingCount;

    public SellerRatingSummaryResponse() {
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