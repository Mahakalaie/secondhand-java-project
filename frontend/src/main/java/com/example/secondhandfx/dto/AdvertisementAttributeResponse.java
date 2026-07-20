package com.example.secondhandfx.dto;

public class AdvertisementAttributeResponse {

    private String attributeName;
    private String attributeValue;

    public AdvertisementAttributeResponse() {
    }

    public String getAttributeName() {
        return attributeName;
    }

    public String getAttributeValue() {
        return attributeValue;
    }

    @Override
    public String toString() {
        return attributeName + ": " + attributeValue;
    }
}
