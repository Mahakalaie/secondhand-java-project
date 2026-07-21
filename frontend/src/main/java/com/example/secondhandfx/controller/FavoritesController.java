package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.AdvertisementListResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class FavoritesController {

    @FXML private ListView<AdvertisementListResponse> favoritesListView;
    @FXML private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void initialize() {
        loadFavorites();
    }

    private void loadFavorites() {
        if (!UserSession.isLoggedIn()) {
            messageLabel.setText("Please login first");
            return;
        }

        try {
            ApiResponse response = apiClient.get("/api/favorites", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            AdvertisementListResponse[] favorites = gson.fromJson(response.getBody(), AdvertisementListResponse[].class);

            favoritesListView.getItems().clear();

            if (favorites != null) {
                for (AdvertisementListResponse favorite : favorites) {
                    favoritesListView.getItems().add(favorite);
                }
            }

            if (favoritesListView.getItems().isEmpty()) {
                messageLabel.setText("You don't have any favorite advertisements");
            } else {
                messageLabel.setText("");
            }

        } catch (Exception e) {
            messageLabel.setText("Could not load favorites");
        }
    }

    @FXML
    private void handleOpenAdvertisement() {
        AdvertisementListResponse selectedAd = favoritesListView.getSelectionModel().getSelectedItem();

        if (selectedAd == null) {
            return;
        }

        SceneManager.showAdvertisementDetailsPage(selectedAd.getId());
    }

    @FXML
    private void handleRemoveFavorite() {
        AdvertisementListResponse selectedAd = favoritesListView.getSelectionModel().getSelectedItem();

        if (selectedAd == null) {
            messageLabel.setText("Please select an advertisement first");
            return;
        }

        try {
            ApiResponse response = apiClient.delete("/api/favorites/" + selectedAd.getId(), UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            loadFavorites();
            messageLabel.setText("Advertisement removed from favorites");

        } catch (Exception e) {
            messageLabel.setText("Could not remove advertisement from favorites");
        }
    }

    @FXML
    private void handleRefresh() {
        loadFavorites();
    }

    @FXML
    private void handleBack() {
        SceneManager.showHomePage();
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
}