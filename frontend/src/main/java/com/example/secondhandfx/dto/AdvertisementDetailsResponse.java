package com.example.secondhandfx.dto;

import java.util.List;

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
    private Integer sellerId;
    private String itemCondition;
    private List<String> imageUrls;
    private List<AdvertisementAttributeResponse> attributes;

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

    public Integer getSellerId() {
        return sellerId;
    }

    public String getItemCondition() {
        return itemCondition;
    }

    public List<String> getImageUrls() { return imageUrls; }

    public List<AdvertisementAttributeResponse> getAttributes() { return attributes; }
}