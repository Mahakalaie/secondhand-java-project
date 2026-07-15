package com.example.secondhand.dto.advertisement;

import jakarta.validation.constraints.Positive;

public class AdvertisementUpdateRequest {

    private String title;

    private String description;

    @Positive(message = "Price must be positive")
    private Long price;

    private Integer cityId;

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

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }
}
