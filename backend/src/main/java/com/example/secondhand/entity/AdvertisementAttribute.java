package com.example.secondhand.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "advertisement_attributes")
public class AdvertisementAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisement_id", nullable = false)
    private Advertisement advertisement;

    @Column(name = "attribute_name", nullable = false)
    private String attributeName;

    @Column(name = "attribute_value", nullable = false)
    private String attributeValue;

    public AdvertisementAttribute() {
    }

    public AdvertisementAttribute(Advertisement advertisement, String attributeName, String attributeValue) {
        this.advertisement = advertisement;
        this.attributeName = attributeName;
        this.attributeValue = attributeValue;
    }

    public Integer getId() {
        return id;
    }

    public Advertisement getAdvertisement() {
        return advertisement;
    }

    public void setAdvertisement(Advertisement advertisement) {
        this.advertisement = advertisement;
    }

    public String getAttributeName() {
        return attributeName;
    }

    public void setAttributeName(String attributeName) {
        this.attributeName = attributeName;
    }

    public String getAttributeValue() {
        return attributeValue;
    }

    public void setAttributeValue(String attributeValue) {
        this.attributeValue = attributeValue;
    }
}