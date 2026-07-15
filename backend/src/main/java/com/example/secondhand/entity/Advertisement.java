package com.example.secondhand.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "advertisements")
public class Advertisement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "price", nullable = false)
    private long price;

    @Enumerated(EnumType.STRING)
    @Column(name = "item_condition")
    private ItemCondition itemCondition;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @Enumerated(EnumType.STRING)
    @Column(name = "ad_status", nullable = false)
    private AdStatus adStatus;

    @Column(name = "createdAt", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Advertisement(String title, String description, long price, User owner, Category category, City city) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.owner = owner;
        this.category = category;
        this.city = city;
        this.itemCondition = ItemCondition.USED;
        adStatus = AdStatus.PENDING;
        createdAt = LocalDateTime.now();
    }

    public Advertisement(String title, String description, long price, ItemCondition itemCondition, User owner, Category category, City city) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.itemCondition = itemCondition;
        this.owner = owner;
        this.category = category;
        this.city = city;
        adStatus = AdStatus.PENDING;
        createdAt = LocalDateTime.now();
    }

    public Advertisement() {}

    @PrePersist
    private void prePersist() {
        createdAt = LocalDateTime.now();

        if (adStatus == null) {
            adStatus = AdStatus.PENDING;
        }

        if (itemCondition == null) {
            itemCondition = ItemCondition.USED;
        }
    }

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

    public ItemCondition getItemCondition() {
        return itemCondition;
    }

    public void setItemCondition(ItemCondition itemCondition) {
        this.itemCondition = itemCondition;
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