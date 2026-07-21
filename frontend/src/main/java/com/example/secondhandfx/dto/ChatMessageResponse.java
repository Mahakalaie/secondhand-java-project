package com.example.secondhandfx.dto;

public class ChatMessageResponse {

    private Integer id;
    private Integer conversationId;
    private Integer senderId;
    private String senderUsername;
    private String content;
    private String sentAt;
    private boolean read;

    public ChatMessageResponse() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getConversationId() {
        return conversationId;
    }

    public Integer getSenderId() {
        return senderId;
    }

    public String getSenderUsername() {
        return senderUsername;
    }

    public String getContent() {
        return content;
    }

    public String getSentAt() {
        return sentAt;
    }

    public boolean isRead() {
        return read;
    }
}
