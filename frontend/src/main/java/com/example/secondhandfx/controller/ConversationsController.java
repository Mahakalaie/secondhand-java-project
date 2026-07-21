package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.ConversationResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class ConversationsController {

    @FXML private ListView<ConversationResponse> conversationsListView;
    @FXML private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void initialize() {
        loadConversations();
    }

    private void loadConversations() {
        if (!UserSession.isLoggedIn()) {
            messageLabel.setText("Please login first");
            return;
        }

        try {
            ApiResponse response = apiClient.get("/api/conversations", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            ConversationResponse[] conversations =
                    gson.fromJson(response.getBody(), ConversationResponse[].class);

            conversationsListView.getItems().clear();

            if (conversations != null) {
                for (ConversationResponse conversation : conversations) {
                    conversationsListView.getItems().add(conversation);
                }
            }

            if (conversationsListView.getItems().isEmpty()) {
                messageLabel.setText("You don't have any conversations");
            } else {
                messageLabel.setText("");
            }

        } catch (Exception e) {
            messageLabel.setText("Could not load conversations");
        }
    }

    @FXML
    private void handleOpenConversation() {
        ConversationResponse selectedConversation =
                conversationsListView.getSelectionModel().getSelectedItem();

        if (selectedConversation == null) {
            return;
        }

        SceneManager.showChatPage(selectedConversation.getId());
    }

    @FXML
    private void handleRefresh() {
        loadConversations();
    }

    @FXML
    private void handleBack() {
        SceneManager.showHomePage();
    }

    private void showError(ApiResponse response) {
        try {
            ErrorResponse errorResponse =
                    gson.fromJson(response.getBody(), ErrorResponse.class);

            if (errorResponse != null) {
                messageLabel.setText(errorResponse.toDisplayText());
            } else {
                messageLabel.setText("Request failed");
            }

        } catch (Exception e) {
            messageLabel.setText("Request failed");
        }
    }
}