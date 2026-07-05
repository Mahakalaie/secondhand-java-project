package com.example.secondhand.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ad_images")
public class AdImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "url", nullable = false)
    private String url;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisement_id", nullable = false)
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