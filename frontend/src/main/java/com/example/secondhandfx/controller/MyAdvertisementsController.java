package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.AdvertisementListResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class MyAdvertisementsController {

    @FXML private ComboBox<String> statusComboBox;

    @FXML private ListView<AdvertisementListResponse> myAdvertisementsListView;

    @FXML private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    private AdvertisementListResponse[] allAdvertisements;

    @FXML
    private void initialize() {
        fillStatusBox();
        loadMyAdvertisements();
    }

    private void fillStatusBox() {
        statusComboBox.getItems().add("All");
        statusComboBox.getItems().add("PENDING");
        statusComboBox.getItems().add("ACTIVE");
        statusComboBox.getItems().add("REJECTED");
        statusComboBox.getItems().add("DELETED");
        statusComboBox.getItems().add("SOLD");

        statusComboBox.setValue("All");
    }

    private void loadMyAdvertisements() {
        try {
            if (!UserSession.isLoggedIn()) {
                messageLabel.setText("Please login first");
                return;
            }

            ApiResponse response = apiClient.get("/api/advertisements/my", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            allAdvertisements = gson.fromJson(response.getBody(), AdvertisementListResponse[].class);

            showSelectedStatus();

            messageLabel.setText("My advertisements loaded");

        } catch (Exception e) {
            messageLabel.setText("Could not load my advertisements");
        }
    }

    private void showSelectedStatus() {
        myAdvertisementsListView.getItems().clear();

        String selectedStatus = statusComboBox.getValue();

        if (allAdvertisements == null) {
            return;
        }

        for (AdvertisementListResponse advertisement : allAdvertisements) {
            if (selectedStatus == null || selectedStatus.equals("All")) {
                myAdvertisementsListView.getItems().add(advertisement);
            } else if (selectedStatus.equals(advertisement.getStatus())) {
                myAdvertisementsListView.getItems().add(advertisement);
            }
        }
    }

    @FXML
    private void handleFilter() {
        showSelectedStatus();
        messageLabel.setText("Filter applied");
    }

    @FXML
    private void handleRefresh() {
        loadMyAdvertisements();
    }

    @FXML
    private void handleEdit() {
        AdvertisementListResponse selectedAd = myAdvertisementsListView.getSelectionModel().getSelectedItem();

        if (selectedAd == null) {
            messageLabel.setText("Please select an advertisement first");
            return;
        }

        SceneManager.showEditAdvertisementPage(selectedAd.getId());
    }

    @FXML
    private void handleDelete() {
        AdvertisementListResponse selectedAd = myAdvertisementsListView.getSelectionModel().getSelectedItem();

        if (selectedAd == null) {
            messageLabel.setText("Please select an advertisement first");
            return;
        }

        try {
            ApiResponse response = apiClient.delete("/api/advertisements/" + selectedAd.getId(), UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            messageLabel.setText("Advertisement deleted");
            loadMyAdvertisements();

        } catch (Exception e) {
            messageLabel.setText("Delete failed");
        }
    }

    @FXML
    private void handleMarkAsSold() {
        AdvertisementListResponse selectedAd = myAdvertisementsListView.getSelectionModel().getSelectedItem();

        if (selectedAd == null) {
            messageLabel.setText("Please select an advertisement first");
            return;
        }

        try {
            ApiResponse response = apiClient.put("/api/advertisements/" + selectedAd.getId() + "/sold", "{}", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            messageLabel.setText("Advertisement marked as sold");
            loadMyAdvertisements();

        } catch (Exception e) {
            messageLabel.setText("Mark as sold failed");
        }
    }

    @FXML
    private void handleViewDetails() {
        AdvertisementListResponse selectedAd = myAdvertisementsListView.getSelectionModel().getSelectedItem();

        if (selectedAd == null) {
            messageLabel.setText("Please select an advertisement first");
            return;
        }

        messageLabel.setText("Selected advertisement id: " + selectedAd.getId());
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