package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.AdvertisementCreatedResponse;
import com.example.secondhandfx.dto.CategoryResponse;
import com.example.secondhandfx.dto.CityResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateAdvertisementController {

    @FXML
    private TextField titleField;

    @FXML
    private TextArea descriptionField;

    @FXML
    private TextField priceField;

    @FXML
    private ComboBox<CategoryResponse> categoryComboBox;

    @FXML
    private ComboBox<CityResponse> cityComboBox;

    @FXML
    private ComboBox<String> conditionComboBox;

    @FXML
    private VBox attributesContainer;

    @FXML
    private TextField imageUrlField;

    @FXML
    private ListView<String> imagesListView;

    @FXML
    private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    private final List<HBox> attributeRows = new ArrayList<>();

    @FXML
    public void initialize() {
        conditionComboBox.getItems().addAll("NEW", "LIKE_NEW", "USED", "DAMAGED", "NEEDS_REPAIR");

        loadCategories();
        loadCities();
    }

    private void loadCategories() {
        try {
            String body = apiClient.get("/api/categories").getBody();
            Type listType = new TypeToken<List<CategoryResponse>>() {
            }.getType();

            List<CategoryResponse> categories = gson.fromJson(body, listType);
            if (categories != null) {
                categoryComboBox.getItems().setAll(categories);
            }
        } catch (Exception e) {
            setError("Could not load categories");
        }
    }

    private void loadCities() {
        try {
            String body = apiClient.get("/api/cities").getBody();
            Type listType = new TypeToken<List<CityResponse>>() {
            }.getType();

            List<CityResponse> cities = gson.fromJson(body, listType);
            if (cities != null) {
                cityComboBox.getItems().setAll(cities);
            }
        } catch (Exception e) {
            setError("Could not load cities");
        }
    }

    @FXML
    private void handleAddAttributeRow() {
        TextField nameField = new TextField();
        nameField.setPromptText("Attribute name (e.g. Color)");
        nameField.setPrefWidth(230);

        TextField valueField = new TextField();
        valueField.setPromptText("Attribute value (e.g. Red)");
        valueField.setPrefWidth(230);

        Button removeButton = new Button("Remove");

        HBox row = new HBox(8.0, nameField, valueField, removeButton);

        removeButton.setOnAction(e -> {
            attributesContainer.getChildren().remove(row);
            attributeRows.remove(row);
        });

        attributeRows.add(row);
        attributesContainer.getChildren().add(row);
    }

    @FXML
    private void handleAddImage() {
        String url = imageUrlField.getText().trim();

        if (url.isBlank()) {
            setError("Enter an image URL before adding it");
            return;
        }

        imagesListView.getItems().add(url);
        imageUrlField.clear();
    }

    @FXML
    private void handleRemoveImage() {
        String selected = imagesListView.getSelectionModel().getSelectedItem();

        if (selected != null) {
            imagesListView.getItems().remove(selected);
        }
    }

    @FXML
    private void handleCreateAdvertisement() {

        String title = titleField.getText().trim();
        String description = descriptionField.getText().trim();
        String priceText = priceField.getText().trim();
        CategoryResponse category = categoryComboBox.getValue();
        CityResponse city = cityComboBox.getValue();
        String condition = conditionComboBox.getValue();

        if (title.isBlank() || description.isBlank() || priceText.isBlank()) {
            setError("Title, description and price are required");
            return;
        }

        if (category == null) {
            setError("Please select a category");
            return;
        }

        if (city == null) {
            setError("Please select a city");
            return;
        }

        long price;
        try {
            price = Long.parseLong(priceText);
        } catch (NumberFormatException e) {
            setError("Price must be a valid number");
            return;
        }

        if (price <= 0) {
            setError("Price must be positive");
            return;
        }

        List<Map<String, String>> attributes = collectAttributes();

        Map<String, Object> request = new HashMap<>();
        request.put("title", title);
        request.put("description", description);
        request.put("price", price);
        request.put("categoryId", category.getId());
        request.put("cityId", city.getId());

        if (condition != null) {
            request.put("itemCondition", condition);
        }
        if (!attributes.isEmpty()) {
            request.put("attributes", attributes);
        }

        String jsonBody = gson.toJson(request);

        try {
            ApiResponse response = apiClient.post("/api/advertisements", jsonBody, UserSession.getToken());

            if (!response.isSuccess()) {
                setError(extractErrorMessage(response.getBody()));
                return;
            }

            AdvertisementCreatedResponse created = gson.fromJson(response.getBody(), AdvertisementCreatedResponse.class);

            List<String> imageErrors = new ArrayList<>();
            if (created != null && created.getAdvertisementId() != null) {
                imageErrors = uploadImages(created.getAdvertisementId());
            }

            if (!imageErrors.isEmpty()) {
                StringBuilder message = new StringBuilder();
                message.append("Advertisement created and pending admin review, but ")
                        .append(imageErrors.size())
                        .append(" image(s) failed to upload.");
                for (String imageError : imageErrors) {
                    message.append("\n- ").append(imageError);
                }
                setSuccess(message.toString());
            } else {
                setSuccess("Advertisement created successfully and pending admin review.");
            }

            clearForm();

        } catch (Exception e) {
            setError("Backend is not available or the request failed");
        }
    }

    private List<String> uploadImages(Integer advertisementId) {
        List<String> errors = new ArrayList<>();

        for (String url : imagesListView.getItems()) {
            Map<String, Object> imageRequest = new HashMap<>();
            imageRequest.put("url", url);
            imageRequest.put("advertisementId", advertisementId);

            try {
                ApiResponse imageResponse = apiClient.post(
                        "/api/ad_images",
                        gson.toJson(imageRequest),
                        UserSession.getToken()
                );

                if (!imageResponse.isSuccess()) {
                    errors.add(url + ": " + extractErrorMessage(imageResponse.getBody()));
                }
            } catch (Exception e) {
                errors.add(url + ": Backend is not available or the request failed");
            }
        }

        return errors;
    }

    private List<Map<String, String>> collectAttributes() {
        List<Map<String, String>> attributes = new ArrayList<>();

        for (HBox row : attributeRows) {
            TextField nameField = (TextField) row.getChildren().get(0);
            TextField valueField = (TextField) row.getChildren().get(1);

            String name = nameField.getText().trim();
            String value = valueField.getText().trim();

            if (!name.isBlank() && !value.isBlank()) {
                Map<String, String> attribute = new HashMap<>();
                attribute.put("attributeName", name);
                attribute.put("attributeValue", value);
                attributes.add(attribute);
            }
        }

        return attributes;
    }

    private String extractErrorMessage(String responseBody) {
        try {
            ErrorResponse error = gson.fromJson(responseBody, ErrorResponse.class);
            return error != null ? error.toDisplayText() : "Request failed";
        } catch (Exception e) {
            return "Request failed";
        }
    }

    private void setError(String text) {
        messageLabel.getStyleClass().removeAll("success-label");
        if (!messageLabel.getStyleClass().contains("error-label")) {
            messageLabel.getStyleClass().add("error-label");
        }
        messageLabel.setText(text);
    }

    private void setSuccess(String text) {
        messageLabel.getStyleClass().removeAll("error-label");
        if (!messageLabel.getStyleClass().contains("success-label")) {
            messageLabel.getStyleClass().add("success-label");
        }
        messageLabel.setText(text);
    }

    private void clearForm() {
        titleField.clear();
        descriptionField.clear();
        priceField.clear();
        categoryComboBox.setValue(null);
        cityComboBox.setValue(null);
        conditionComboBox.setValue(null);
        attributesContainer.getChildren().removeAll(attributeRows);
        attributeRows.clear();
        imagesListView.getItems().clear();
        imageUrlField.clear();
    }

    @FXML
    private void handleBackToHome() {
        SceneManager.showHomePage();
    }
}
