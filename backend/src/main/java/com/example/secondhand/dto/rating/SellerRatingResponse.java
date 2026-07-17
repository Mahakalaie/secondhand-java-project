package com.example.secondhand.dto.rating;

public class SellerRatingResponse {

    private Integer id;
    private Integer advertisementId;
    private String advertisementTitle;
    private Integer buyerId;
    private String buyerUsername;
    private Integer sellerId;
    private String sellerUsername;
    private int rate;
    private String comment;

    public SellerRatingResponse() {
    }

    public SellerRatingResponse(Integer id, Integer advertisementId, String advertisementTitle, Integer buyerId, String buyerUsername, Integer sellerId, String sellerUsername, int rate, String comment) {
        this.id = id;
        this.advertisementId = advertisementId;
        this.advertisementTitle = advertisementTitle;
        this.buyerId = buyerId;
        this.buyerUsername = buyerUsername;
        this.sellerId = sellerId;
        this.sellerUsername = sellerUsername;
        this.rate = rate;
        this.comment = comment;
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

    public Integer getBuyerId() {
        return buyerId;
    }

    public String getBuyerUsername() {
        return buyerUsername;
    }

    public Integer getSellerId() {
        return sellerId;
    }

    public String getSellerUsername() {
        return sellerUsername;
    }

    public int getRate() {
        return rate;
    }

    public String getComment() {
        return comment;
    }
}