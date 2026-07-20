package com.example.secondhandfx.dto;

public class AdvertisementUpdateRequest {

    private String title;
    private String description;
    private Long price;
    private Integer cityId;
    private String itemCondition;

    public AdvertisementUpdateRequest(String title, String description, Long price, Integer cityId, String itemCondition) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.cityId = cityId;
        this.itemCondition = itemCondition;
    }
}