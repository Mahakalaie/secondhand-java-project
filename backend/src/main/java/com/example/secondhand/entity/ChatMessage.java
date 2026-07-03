package com.example.secondhand.entity;

import java.time.LocalDateTime;

public class ChatMessage {

    private Integer id;
    private Conversation conversation;
    private User sender;
    private String content;
    private LocalDateTime sentAt;
    private Boolean read;

    public ChatMessage() {
    }

    public ChatMessage(Conversation conversation, User sender, String content, LocalDateTime sentAt, Boolean read) {
        this.conversation = conversation;
        this.sender = sender;
        this.content = content;
        this.sentAt = sentAt;
        this.read = read;
    }

    public Integer getId() {
        return id;
    }

    public Conversation getConversation() {
        return conversation;
    }

    public User getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public Boolean getRead() {
        return read;
    }

    public void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public void setRead(Boolean read) {
        this.read = read;
    }
}