package com.example.secondhand.dto.advertisement;

public class AdvertisementCreatedResponse {

    private Integer advertisementId;
    private Integer categoryId;

    public AdvertisementCreatedResponse() {
    }

    public AdvertisementCreatedResponse(Integer advertisementId, Integer categoryId) {
        this.advertisementId = advertisementId;
        this.categoryId = categoryId;
    }

    public Integer getAdvertisementId() {
        return advertisementId;
    }

    public void setAdvertisementId(Integer advertisementId) {
        this.advertisementId = advertisementId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }
}
