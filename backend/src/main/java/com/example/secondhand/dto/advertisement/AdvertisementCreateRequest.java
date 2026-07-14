package com.example.secondhand.dto.advertisement;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AdvertisementCreateRequest {

    @NotBlank(message = "title can't be empty")
    private String title;

    @NotBlank(message = "description can't be empty")
    private String description;

    @Positive(message = "price must be positive")
    private long price;

    @NotNull(message = "no user found to create an advertisement")
    private Integer ownerId;

    @NotBlank(message = "category can't be empty")
    private Integer categoryId;

    @NotBlank(message = "city can't be empty")
    private Integer cityId;

    public AdvertisementCreateRequest() {
    }

    public AdvertisementCreateRequest(String title, String description, long price, Integer ownerId,
                                      Integer categoryId, Integer cityId) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.ownerId = ownerId;
        this.categoryId = categoryId;
        this.cityId = cityId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public Integer getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Integer ownerId) {
        this.ownerId = ownerId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }
}
