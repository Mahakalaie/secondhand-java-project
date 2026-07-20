package com.example.secondhand.dto.advertisement;

import java.time.LocalDateTime;
import java.util.List;

public class AdvertisementDetailsResponse {

    private Integer id;
    private String title;
    private String description;
    private long price;
    private String categoryName;
    private String cityName;
    private String status;
    private LocalDateTime createdAt;
    private String sellerUsername;
    private Integer sellerId;
    private String itemCondition;
    private List<String> imageUrls;
    private List<AdvertisementAttributeRequest> attributes;

    public AdvertisementDetailsResponse() {
    }

    public AdvertisementDetailsResponse(Integer id, String title, String description, long price, String categoryName, String cityName, String status, LocalDateTime createdAt, String sellerUsername, Integer sellerId, String itemCondition, List<String> imageUrls, List<AdvertisementAttributeRequest> attributes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.categoryName = categoryName;
        this.cityName = cityName;
        this.status = status;
        this.createdAt = createdAt;
        this.sellerUsername = sellerUsername;
        this.sellerId = sellerId;
        this.itemCondition = itemCondition;
        this.imageUrls = imageUrls;
        this.attributes = attributes;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getSellerUsername() {
        return sellerUsername;
    }

    public Integer getSellerId() { return sellerId; }

    public String getItemCondition() {
        return itemCondition;
    }

    public List<String> getImageUrls() {
        return imageUrls;
    }

    public List<AdvertisementAttributeRequest> getAttributes() {
        return attributes;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public void setSellerUsername(String sellerUsername) {
        this.sellerUsername = sellerUsername;
    }

    public void setSellerId(Integer sellerId) { this.sellerId = sellerId; }

    public void setItemCondition(String itemCondition) {
        this.itemCondition = itemCondition;
    }

    public void setImageUrls(List<String> imageUrls) {
        this.imageUrls = imageUrls;
    }

    public void setAttributes(List<AdvertisementAttributeRequest> attributes) {
        this.attributes = attributes;
    }
}