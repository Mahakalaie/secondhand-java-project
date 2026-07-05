package com.example.secondhand.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "favorites",
        uniqueConstraints =
        @UniqueConstraint(
                columnNames = {"user_id", "advertisement_id"}
        )
)
public class Favorite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisement_id", nullable = false)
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