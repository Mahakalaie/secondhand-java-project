package com.example.secondhand.dto.admin;

public class AdminReviewRequest {

    private String note;

    public AdminReviewRequest() {
    }

    public AdminReviewRequest(String note) {
        this.note = note;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}