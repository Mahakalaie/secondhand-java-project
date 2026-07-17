package com.example.secondhand.dto.advertisement;

import com.example.secondhand.entity.ItemCondition;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class AdvertisementUpdateRequest {

    private String title;

    private String description;

    @Positive(message = "Price must be positive")
    private Long price;

    private Integer cityId;

    private ItemCondition itemCondition;

    private List<AdvertisementAttributeRequest> attributes;

    public AdvertisementUpdateRequest() {
    }

    public AdvertisementUpdateRequest(String title, String description, Long price, Integer cityId, ItemCondition itemCondition, List<AdvertisementAttributeRequest> attributes) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.cityId = cityId;
        this.itemCondition = itemCondition;
        this.attributes = attributes;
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

    public ItemCondition getItemCondition() {
        return itemCondition;
    }

    public void setItemCondition(ItemCondition itemCondition) {
        this.itemCondition = itemCondition;
    }

    public List<AdvertisementAttributeRequest> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<AdvertisementAttributeRequest> attributes) {
        this.attributes = attributes;
    }
}