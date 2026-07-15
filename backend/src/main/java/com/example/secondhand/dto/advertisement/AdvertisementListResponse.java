package com.example.secondhand.dto.advertisement;

import java.time.LocalDateTime;

public class AdvertisementListResponse {

    private Integer id;
    private String title;
    private long price;
    private String categoryName;
    private String cityName;
    private String status;
    private LocalDateTime createdAt;
    private String firstImageUrl;
    private String itemCondition;

    public AdvertisementListResponse() {
    }

    public AdvertisementListResponse(Integer id, String title, long price, String categoryName, String cityName, String status, LocalDateTime createdAt, String firstImageUrl, String itemCondition) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.categoryName = categoryName;
        this.cityName = cityName;
        this.status = status;
        this.createdAt = createdAt;
        this.firstImageUrl = firstImageUrl;
        this.itemCondition = itemCondition;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getFirstImageUrl() {
        return firstImageUrl;
    }

    public String getItemCondition() {
        return itemCondition;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setFirstImageUrl(String firstImageUrl) {
        this.firstImageUrl = firstImageUrl;
    }

    public void setItemCondition(String itemCondition) {
        this.itemCondition = itemCondition;
    }
}