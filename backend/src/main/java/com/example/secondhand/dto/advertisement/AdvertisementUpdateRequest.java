package com.example.secondhand.dto.advertisement;

import com.example.secondhand.entity.ItemCondition;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public class AdvertisementUpdateRequest {

    @Pattern(regexp = "(?s).*\\S.*", message = "title can't be empty")
    @Size(max = 100, message = "title must be at most 100 characters")
    private String title;

    @Pattern(regexp = "(?s).*\\S.*", message = "description can't be empty")
    @Size(max = 2000, message = "description must be at most 2000 characters")
    private String description;

    @Positive(message = "price must be positive")
    private Long price;

    @Positive(message = "city id must be positive")
    private Integer cityId;

    private ItemCondition itemCondition;

    @Valid
    @Size(max = 20, message = "attributes must contain at most 20 items")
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