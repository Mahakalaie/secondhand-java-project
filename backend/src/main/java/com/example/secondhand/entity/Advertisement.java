package com.example.secondhand.entity;

import java.time.LocalDateTime;

public class Advertisement {
    private Integer id;
    private String title;
    private String description;
    private long price;
    private User owner;
    private Category category;
    private City city;
    private AdStatus adStatus;
    private LocalDateTime createdAt;

    public Advertisement(String title, String description, long price, User owner, Category category, City city) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.owner = owner;
        this.category = category;
        this.city = city;
        adStatus = AdStatus.PENDING;
        createdAt = LocalDateTime.now();
    }

    public Advertisement() {}

    public Integer getId() {
        return id;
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

    public User getOwner() {
        return owner;
    }

    public Category getCategory() {
        return category;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public AdStatus getAdStatus() {
        return adStatus;
    }

    public void setAdStatus(AdStatus adStatus) {
        this.adStatus = adStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
