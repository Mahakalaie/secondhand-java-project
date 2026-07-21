package com.example.secondhandfx.dto;

public class AdImageRequest {

    private String url;
    private Integer advertisementId;

    public AdImageRequest(String url, Integer advertisementId) {
        this.url = url;
        this.advertisementId = advertisementId;
    }
}
