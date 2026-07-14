package com.example.secondhand.dto.adImage;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.URL;

public class AdImageRequest {

    @NotBlank(message = "Image url can't be empty")
    @URL(message = "URL format must be valid")
    private String url;

    @NotNull(message = "No ad found to add image to")
    private Integer advertisementId;

    public AdImageRequest() {
    }

    public AdImageRequest(String url, Integer advertisementId) {
        this.url = url;
        this.advertisementId = advertisementId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Integer getAdvertisementId() {
        return advertisementId;
    }

    public void setAdvertisementId(Integer advertisementId) {
        this.advertisementId = advertisementId;
    }
}
