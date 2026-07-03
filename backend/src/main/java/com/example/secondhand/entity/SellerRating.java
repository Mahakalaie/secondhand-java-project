package com.example.secondhand.entity;

public class SellerRating {

    private Integer id;
    private User buyer;
    private Advertisement advertisement;
    private int rate;
    private String comment;

    public SellerRating() {
    }

    public SellerRating(User buyer, Advertisement advertisement, int rate, String comment) {
        this.buyer = buyer;
        this.advertisement = advertisement;
        this.rate = rate;
        this.comment = comment;
    }

    public Integer getId() {
        return id;
    }

    public User getBuyer() {
        return buyer;
    }

    public Advertisement getAdvertisement() {
        return advertisement;
    }

    public int getRate() {
        return rate;
    }

    public String getComment() {
        return comment;
    }

    public void setBuyer(User buyer) {
        this.buyer = buyer;
    }

    public void setAdvertisement(Advertisement advertisement) {
        this.advertisement = advertisement;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}