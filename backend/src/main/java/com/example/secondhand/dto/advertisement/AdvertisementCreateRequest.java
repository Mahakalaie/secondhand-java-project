package com.example.secondhand.dto.advertisement;

import com.example.secondhand.entity.ItemCondition;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class AdvertisementCreateRequest {

    @NotBlank(message = "title can't be empty")
    private String title;

    @NotBlank(message = "description can't be empty")
    private String description;

    @Positive(message = "price must be positive")
    private long price;

    @NotNull(message = "category can't be empty")
    private Integer categoryId;

    @NotNull(message = "city can't be empty")
    private Integer cityId;

    private ItemCondition itemCondition;

    private List<AdvertisementAttributeRequest> attributes;

    public AdvertisementCreateRequest() {
    }

    public AdvertisementCreateRequest(String title, String description, long price, Integer categoryId, Integer cityId, ItemCondition itemCondition, List<AdvertisementAttributeRequest> attributes) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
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

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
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