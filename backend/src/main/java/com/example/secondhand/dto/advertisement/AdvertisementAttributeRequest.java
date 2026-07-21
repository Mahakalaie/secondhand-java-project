package com.example.secondhand.dto.advertisement;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AdvertisementAttributeRequest {

    @NotBlank(message = "Attribute name can't be empty")
    @Size(max = 50, message = "Attribute name must be at most 50 characters")
    private String attributeName;

    @NotBlank(message = "Attribute value can't be empty")
    @Size(max = 200, message = "Attribute value must be at most 200 characters")
    private String attributeValue;

    public AdvertisementAttributeRequest() {
    }

    public AdvertisementAttributeRequest(String attributeName, String attributeValue) {
        this.attributeName = attributeName;
        this.attributeValue = attributeValue;
    }

    public String getAttributeName() {
        return attributeName;
    }

    public void setAttributeName(String attributeName) {
        this.attributeName = attributeName;
    }

    public String getAttributeValue() {
        return attributeValue;
    }

    public void setAttributeValue(String attributeValue) {
        this.attributeValue = attributeValue;
    }
}