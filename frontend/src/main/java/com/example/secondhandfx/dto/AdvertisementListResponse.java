package com.example.secondhandfx.dto;

public class AdvertisementListResponse {

    private Integer id;
    private String title;
    private long price;
    private String categoryName;
    private String cityName;
    private String status;
    private String createdAt;
    private String firstImageUrl;
    private String itemCondition;

    public AdvertisementListResponse() {
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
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

    public String getFirstImageUrl() {
        return firstImageUrl;
    }

    public String getItemCondition() {
        return itemCondition;
    }

    @Override
    public String toString() {
        return title + " | " + price + " | " + cityName + " | " + categoryName + " | " + itemCondition;
    }
}