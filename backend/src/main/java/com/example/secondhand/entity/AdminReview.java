package com.example.secondhand.entity;

import java.time.LocalDateTime;

public class AdminReview {

    private Integer id;
    private User admin;
    private Advertisement advertisement;
    private AdminReviewStatus status;
    private String note;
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