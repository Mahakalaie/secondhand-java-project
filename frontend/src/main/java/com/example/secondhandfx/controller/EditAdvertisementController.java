package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.AdvertisementDetailsResponse;
import com.example.secondhandfx.dto.AdvertisementUpdateRequest;
import com.example.secondhandfx.dto.CityResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.dto.AdImageRequest;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;

public class EditAdvertisementController {

    @FXML private TextField advertisementIdField;

    @FXML private Label categoryLabel;

    @FXML private Label statusLabel;

    @FXML private TextField titleField;

    @FXML private TextArea descriptionArea;

    @FXML private TextField priceField;

    @FXML private ComboBox<CityResponse> cityComboBox;

    @FXML private ComboBox<String> conditionComboBox;

    @FXML private TextField imageUrlField;

    @FXML private ListView<String> imagesListView;

    @FXML private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void initialize() {
        fillConditionBox();
        loadCities();
        loadAdvertisement();
    }

    private void fillConditionBox() {
        conditionComboBox.getItems().add("NEW");
        conditionComboBox.getItems().add("LIKE_NEW");
        conditionComboBox.getItems().add("USED");
        conditionComboBox.getItems().add("DAMAGED");
        conditionComboBox.getItems().add("NEEDS_REPAIR");

        conditionComboBox.setValue("USED");
    }

    private void loadCities() {
        try {
            ApiResponse response = apiClient.get("/api/cities");

            if (!response.isSuccess()) {
                messageLabel.setText("Could not load cities");
                return;
            }

            CityResponse[] cities = gson.fromJson(response.getBody(), CityResponse[].class);

            cityComboBox.getItems().clear();

            if (cities != null) {
                for (CityResponse city : cities) {
                    cityComboBox.getItems().add(city);
                }
            }

        } catch (Exception e) {
            messageLabel.setText("Could not load cities");
        }
    }

    private void loadAdvertisement() {
        try {
            Integer advertisementId = SceneManager.getSelectedAdvertisementId();

            if (advertisementId == null) {
                messageLabel.setText("No advertisement selected");
                return;
            }

            if (!UserSession.isLoggedIn()) {
                messageLabel.setText("Please login first");
                return;
            }

            ApiResponse response = apiClient.get("/api/advertisements/" + advertisementId + "/edit", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            AdvertisementDetailsResponse advertisement = gson.fromJson(response.getBody(), AdvertisementDetailsResponse.class);

            advertisementIdField.setText(String.valueOf(advertisement.getId()));
            titleField.setText(advertisement.getTitle());
            descriptionArea.setText(advertisement.getDescription());
            priceField.setText(String.valueOf(advertisement.getPrice()));
            categoryLabel.setText("Category: " + advertisement.getCategoryName());
            statusLabel.setText("Status: " + advertisement.getStatus());

            if (advertisement.getItemCondition() != null) {
                conditionComboBox.setValue(advertisement.getItemCondition());
            }

            selectCity(advertisement.getCityName());
            loadImages(advertisement.getImageUrls());

            messageLabel.setText("Advertisement loaded");

        } catch (Exception e) {
            messageLabel.setText("Could not load advertisement");
        }
    }

    private void loadImages(List<String> imageUrls) {
        imagesListView.getItems().clear();
        if (imageUrls != null) {
            imagesListView.getItems().addAll(imageUrls);
        }
    }

    private void selectCity(String cityName) {
        if (cityName == null) {
            return;
        }

        for (CityResponse city : cityComboBox.getItems()) {
            if (cityName.equals(city.getName())) {
                cityComboBox.setValue(city);
                return;
            }
        }
    }

    @FXML
    private void handleAddImage() {
        String url = imageUrlField.getText().trim();
        if (url.isBlank()) {
            messageLabel.setText("Enter an image URL before adding it");
            return;
        }
        imagesListView.getItems().add(url);
        imageUrlField.clear();
        messageLabel.setText("Image added to the list");
    }
    @FXML
    private void handleRemoveImage() {
        String selected = imagesListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select an image to remove");
            return;
        }
        imagesListView.getItems().remove(selected);
        messageLabel.setText("Image removed from the list");
    }

    @FXML
    private void handleReload() {
        loadAdvertisement();
    }

    @FXML
    private void handleSave() {
        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();
        String priceText = priceField.getText().trim();

        CityResponse selectedCity = cityComboBox.getValue();
        String selectedCondition = conditionComboBox.getValue();

        if (title.isBlank()) {
            messageLabel.setText("Title is required");
            return;
        }

        if (description.isBlank()) {
            messageLabel.setText("Description is required");
            return;
        }

        if (priceText.isBlank()) {
            messageLabel.setText("Price is required");
            return;
        }

        if (selectedCity == null) {
            messageLabel.setText("City is required");
            return;
        }

        if (selectedCondition == null) {
            messageLabel.setText("Condition is required");
            return;
        }

        try {
            long price = Long.parseLong(priceText);

            if (price <= 0) {
                messageLabel.setText("Price must be greater than zero");
                return;
            }

            Integer advertisementId = Integer.parseInt(advertisementIdField.getText().trim());

            AdvertisementUpdateRequest request = new AdvertisementUpdateRequest(title, description, price, selectedCity.getId(), selectedCondition);

            String json = gson.toJson(request);

            ApiResponse response = apiClient.put("/api/advertisements/" + advertisementId, json, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            List<String> imageErrors = synchronizeImages(advertisementId);
            if (!imageErrors.isEmpty()) {
                StringBuilder builder = new StringBuilder("Advertisement updated, but some images could not be saved:");
                for (String error : imageErrors) {
                    builder.append("\n- ").append(error);
                }
                messageLabel.setText(builder.toString());
                return;
            }

            messageLabel.setText("Advertisement updated successfully");

        } catch (NumberFormatException e) {
            messageLabel.setText("Price must be a number");

        } catch (Exception e) {
            messageLabel.setText("Update failed");
        }
    }

    private List<String> synchronizeImages(Integer advertisementId) {
        List<String> errors = new ArrayList<>();
        try {
            ApiResponse deleteResponse = apiClient.delete("/api/ad_images/" + advertisementId, UserSession.getToken());
            if (!deleteResponse.isSuccess()) {
                errors.add("Could not clear existing images: " + extractErrorMessage(deleteResponse.getBody()));
                return errors;
            }
        } catch (Exception e) {
            errors.add("Could not clear existing images: Backend is not available or the request failed");
            return errors;
        }
        for (String url : imagesListView.getItems()) {
            try {
                AdImageRequest request = new AdImageRequest(url, advertisementId);
                String json = gson.toJson(request);
                ApiResponse imageResponse = apiClient.post("/api/ad_images", json, UserSession.getToken());
                if (!imageResponse.isSuccess()) {
                    errors.add(url + ": " + extractErrorMessage(imageResponse.getBody()));
                }
            } catch (Exception e) {
                errors.add(url + ": Backend is not available or the request failed");
            }
        }
        return errors;
    }

    @FXML
    private void handleBack() {
        SceneManager.showMyAdvertisementsPage();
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

    private String extractErrorMessage(String responseBody) {
        try {
            ErrorResponse errorResponse = gson.fromJson(responseBody, ErrorResponse.class);
            if (errorResponse != null) {
                return errorResponse.toDisplayText();
            }
            return "Request failed";
        } catch (Exception e) {
            return "Request failed";
        }
    }
}