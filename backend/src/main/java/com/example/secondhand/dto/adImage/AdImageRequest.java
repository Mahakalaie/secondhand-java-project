package com.example.secondhand.dto.adImage;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class AdImageRequest {

    @NotBlank(message = "Image url can't be empty")
    @Pattern(
            regexp = "^(https?://|file:/|[a-zA-Z]:\\\\).*$",
            message = "Must be a web URL (http/https), a file URI (file:/), or a local drive path (C:\\)"
    )
    @Size(max = 2048, message = "Image url must be at most 2048 characters")
    private String url;

    @NotNull(message = "No ad found to add image to")
    @Positive(message = "Advertisement id must be positive")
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

    public Integer getAdvertisementId() {
        return advertisementId;
    }
}