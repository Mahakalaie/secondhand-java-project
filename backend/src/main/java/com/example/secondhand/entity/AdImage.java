package com.example.secondhand.entity;

public class AdImage {

    private Integer id;
    private String url;
    private Advertisement advertisement;

    public AdImage() {
    }

    public AdImage(String url, Advertisement advertisement) {
        this.url = url;
        this.advertisement = advertisement;
    }

    public Integer getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public Advertisement getAdvertisement() {
        return advertisement;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setAdvertisement(Advertisement advertisement) {
        this.advertisement = advertisement;
    }
}