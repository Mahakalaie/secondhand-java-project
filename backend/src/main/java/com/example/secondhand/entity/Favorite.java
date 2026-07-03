package com.example.secondhand.entity;

public class Favorite {

    private Integer id;
    private User user;
    private Advertisement advertisement;

    public Favorite() {
    }

    public Favorite(User user, Advertisement advertisement) {
        this.user = user;
        this.advertisement = advertisement;
    }

    public Integer getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Advertisement getAdvertisement() {
        return advertisement;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setAdvertisement(Advertisement advertisement) {
        this.advertisement = advertisement;
    }
}