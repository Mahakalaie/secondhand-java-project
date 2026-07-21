package com.example.secondhand.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "admin_reviews")
public class AdminReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id", nullable = false)
    private User admin;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisement_id", nullable = false, unique = true)
    private Advertisement advertisement;

    @Enumerated(EnumType.STRING)
    @Column(name = "admin_review_status", nullable = false)
    private AdminReviewStatus status;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "reviewedAt", nullable = false)
    private LocalDateTime reviewedAt;

    public AdminReview() {
    }

    public AdminReview(User admin, Advertisement advertisement, AdminReviewStatus status, String note, LocalDateTime reviewedAt) {
        this.admin = admin;
        this.advertisement = advertisement;
        this.status = status;
        this.note = note;
        this.reviewedAt = reviewedAt;
    }

    @PrePersist
    private void prePersist() {
        if (reviewedAt == null) {
            reviewedAt = LocalDateTime.now();
        }
    }

    @PreUpdate
    private void preUpdate() {
        reviewedAt = LocalDateTime.now();
    }

    public Integer getId() {
        return id;
    }

    public User getAdmin() {
        return admin;
    }

    public Advertisement getAdvertisement() {
        return advertisement;
    }

    public AdminReviewStatus getStatus() {
        return status;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setAdmin(User admin) {
        this.admin = admin;
    }

    public void setAdvertisement(Advertisement advertisement) {
        this.advertisement = advertisement;
    }

    public void setStatus(AdminReviewStatus status) {
        this.status = status;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }
}