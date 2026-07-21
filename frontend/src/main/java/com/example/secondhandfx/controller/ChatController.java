package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.ChatMessageResponse;
import com.example.secondhandfx.dto.ConversationResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.Map;
import java.util.Optional;

public class ChatController {

    @FXML private Label advertisementLabel;
    @FXML private Label counterpartLabel;
    @FXML private ListView<ChatMessageResponse> messagesListView;
    @FXML private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    private Integer conversationId;

    @FXML
    private void initialize() {
        if (!UserSession.isLoggedIn()) {
            SceneManager.showLoginPage();
            return;
        }

        conversationId = SceneManager.getSelectedConversationId();

        if (conversationId == null) {
            messageLabel.setText("Conversation not selected");
            return;
        }

        messagesListView.setCellFactory(listView -> new ChatMessageCell());
        messagesListView.setFocusTraversable(false);

        loadConversationHeader();
        loadMessages();
    }

    private void loadConversationHeader() {
        try {
            ApiResponse response = apiClient.get("/api/conversations", UserSession.getToken());

            if (!response.isSuccess()) {
                return;
            }

            ConversationResponse[] conversations =
                    gson.fromJson(response.getBody(), ConversationResponse[].class);

            if (conversations == null) {
                return;
            }

            for (ConversationResponse conversation : conversations) {
                if (conversation.getId() != null && conversation.getId().equals(conversationId)) {
                    advertisementLabel.setText("Advertisement: " + safeText(conversation.getAdvertisementTitle()));
                    counterpartLabel.setText("With: " + safeText(conversation.getCounterpartUsername()));
                    return;
                }
            }

        } catch (Exception e) {

        }
    }

    private void loadMessages() {
        if (conversationId == null) {
            return;
        }

        try {
            ApiResponse response = apiClient.get(
                    "/api/conversations/" + conversationId + "/chat-messages", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            ChatMessageResponse[] messages =
                    gson.fromJson(response.getBody(), ChatMessageResponse[].class);

            messagesListView.getItems().clear();

            if (messages != null) {
                for (ChatMessageResponse message : messages) {
                    messagesListView.getItems().add(message);
                }
            }

            if (messagesListView.getItems().isEmpty()) {
                messageLabel.setText("No messages yet. Start the conversation below.");
            } else {
                messageLabel.setText("");
                messagesListView.scrollTo(messagesListView.getItems().size() - 1);
            }

        } catch (Exception e) {
            messageLabel.setText("Could not load messages");
        }
    }

    @FXML
    private void handleSendMessage() {
        if (conversationId == null) {
            return;
        }

        TextInputDialog messageDialog = new TextInputDialog();
        messageDialog.setTitle("New Message");
        messageDialog.setHeaderText("Send a new message");
        messageDialog.setContentText("Message:");

        Optional<String> messageResult = messageDialog.showAndWait();
        if (messageResult.isEmpty()) {
            return;
        }

        String content = messageResult.get().trim();
        if (content.isEmpty()) {
            messageLabel.setText("Message can't be empty");
            return;
        }

        try {
            Map<String, Object> payload = Map.of("content", content);
            ApiResponse response = apiClient.post(
                    "/api/conversations/" + conversationId + "/chat-messages",
                    gson.toJson(payload),
                    UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            loadMessages();

        } catch (Exception e) {
            messageLabel.setText("Could not send message");
        }
    }

    @FXML
    private void handleRefresh() {
        loadConversationHeader();
        loadMessages();
    }

    @FXML
    private void handleBack() {
        SceneManager.showConversationsPage();
    }

    private void showError(ApiResponse response) {
        try {
            ErrorResponse errorResponse = gson.fromJson(response.getBody(), ErrorResponse.class);

            if (errorResponse != null) {
                messageLabel.setText(errorResponse.toDisplayText());
            } else {
                messageLabel.setText("Request failed");
            }

        } catch (Exception e) {
            messageLabel.setText("Request failed");
        }
    }

    private static String safeText(String value) {
        if (value == null || value.isBlank()) {
            return "-";
        }

        return value;
    }

    private static String formatSentAt(String sentAt) {
        if (sentAt == null || sentAt.isBlank()) {
            return "";
        }

        String value = sentAt.replace("T", "  ");

        if (value.length() >= 17) {
            value = value.substring(0, 17);
        }

        return value;
    }

    private class ChatMessageCell extends ListCell<ChatMessageResponse> {

        private ChatMessageCell() {
            addEventFilter(MouseEvent.MOUSE_PRESSED, Event::consume);
        }

        @Override
        protected void updateItem(ChatMessageResponse message, boolean empty) {
            super.updateItem(message, empty);

            if (empty || message == null) {
                setText(null);
                setGraphic(null);
                return;
            }

            boolean isOwnMessage = message.getSenderId() != null
                    && message.getSenderId().equals(UserSession.getUserId());

            String senderName = isOwnMessage ? "You" : safeText(message.getSenderUsername());

            Label senderLabel = new Label(senderName);
            senderLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");

            Label timeLabel = new Label(formatSentAt(message.getSentAt()));
            timeLabel.getStyleClass().add("subtitle");

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            HBox metaBox = new HBox(8.0);
            metaBox.setAlignment(Pos.CENTER_LEFT);
            if (isOwnMessage) {
                metaBox.getChildren().addAll(timeLabel, spacer, senderLabel);
            } else {
                metaBox.getChildren().addAll(senderLabel, spacer, timeLabel);
            }

            Label contentLabel = new Label(message.getContent());
            contentLabel.setWrapText(true);
            contentLabel.setMaxWidth(480.0);

            VBox bubble = new VBox(4.0, metaBox, contentLabel);
            bubble.setPadding(new Insets(8.0, 12.0, 8.0, 12.0));
            bubble.setMaxWidth(520.0);
            bubble.getStyleClass().add("chat-message-box");
            bubble.getStyleClass().add(isOwnMessage ? "chat-message-own" : "chat-message-other");

            HBox wrapper = new HBox(bubble);
            wrapper.setAlignment(isOwnMessage ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);
            wrapper.setPadding(new Insets(4.0, 4.0, 4.0, 4.0));

            setText(null);
            setGraphic(wrapper);
        }
    }
}
