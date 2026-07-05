package com.example.secondhand.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "seller_ratings",
        uniqueConstraints =
        @UniqueConstraint(
                columnNames = {"seller_id", "buyer_id", "advertisement_id"}
        )
)
public class SellerRating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", nullable = false)
    private User seller;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisement_id", nullable = false)
    private Advertisement advertisement;

    @Column(name = "rate", nullable = false)
    private int rate;

    @Column(name = "comment", columnDefinition = "TEXT")
    private String comment;

    public SellerRating() {
    }

    public SellerRating(User buyer,User seller, Advertisement advertisement, int rate, String comment) {
        this.buyer = buyer;
        this.seller =seller;
        this.advertisement = advertisement;
        this.rate = rate;
        this.comment = comment;
    }

    public Integer getId() {
        return id;
    }

    public User getBuyer() {
        return buyer;
    }

    public User getSeller() { return seller; }

    public Advertisement getAdvertisement() {
        return advertisement;
    }

    public int getRate() {
        return rate;
    }

    public String getComment() {
        return comment;
    }
}