package com.example.secondhandfx.dto;

public class AdvertisementDetailsResponse {

    private Integer id;
    private String title;
    private String description;
    private long price;
    private String categoryName;
    private String cityName;
    private String status;
    private String createdAt;
    private String sellerUsername;
    private String itemCondition;

    public AdvertisementDetailsResponse() {
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public long getPrice() {
        return price;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getCityName() {
        return cityName;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getSellerUsername() {
        return sellerUsername;
    }

    public String getItemCondition() {
        return itemCondition;
    }
}