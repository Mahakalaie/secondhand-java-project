package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.AdminCategoryRequest;
import com.example.secondhandfx.dto.AdminCategoryResponse;
import com.example.secondhandfx.dto.AdminReviewRequest;
import com.example.secondhandfx.dto.AdminUserResponse;
import com.example.secondhandfx.dto.AdvertisementListResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class AdminPanelController {

    @FXML private ComboBox<String> sectionComboBox;
    @FXML private TextField noteField;
    @FXML private TextField categoryNameField;
    @FXML private ListView<String> adminListView;
    @FXML private Label messageLabel;
    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void initialize() {
        fillSectionBox();

        if (!UserSession.isAdmin()) {
            messageLabel.setText("Only admin can use this page");
            return;
        }

        loadSelectedSection();
    }

    private void fillSectionBox() {
        sectionComboBox.getItems().add("Pending Advertisements");
        sectionComboBox.getItems().add("Users");
        sectionComboBox.getItems().add("Categories");
        sectionComboBox.setValue("Pending Advertisements");
    }

    @FXML
    private void handleLoad() {
        loadSelectedSection();
    }

    private void loadSelectedSection() {
        String section = sectionComboBox.getValue();

        if (section == null) {
            messageLabel.setText("Please select a section");
            return;
        }

        if (section.equals("Pending Advertisements")) {
            loadPendingAdvertisements();
        } else if (section.equals("Users")) {
            loadUsers();
        } else if (section.equals("Categories")) {
            loadCategories();
        }
    }

    private void loadPendingAdvertisements() {
        try {
            ApiResponse response = apiClient.get("/api/admin/advertisements/pending", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            AdvertisementListResponse[] advertisements = gson.fromJson(response.getBody(), AdvertisementListResponse[].class);

            adminListView.getItems().clear();

            if (advertisements != null) {
                for (AdvertisementListResponse advertisement : advertisements) {
                    adminListView.getItems().add(makeAdvertisementText(advertisement));
                }
            }

            messageLabel.setText("Pending advertisements loaded");

        } catch (Exception e) {
            messageLabel.setText("Could not load pending advertisements");
        }
    }

    private void loadUsers() {
        try {
            ApiResponse response = apiClient.get("/api/admin/users", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            AdminUserResponse[] users = gson.fromJson(response.getBody(), AdminUserResponse[].class);

            adminListView.getItems().clear();

            if (users != null) {
                for (AdminUserResponse user : users) {
                    adminListView.getItems().add(makeUserText(user));
                }
            }

            messageLabel.setText("Users loaded");

        } catch (Exception e) {
            messageLabel.setText("Could not load users");
        }
    }

    private void loadCategories() {
        try {
            ApiResponse response = apiClient.get("/api/admin/categories", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            AdminCategoryResponse[] categories = gson.fromJson(response.getBody(), AdminCategoryResponse[].class);

            adminListView.getItems().clear();

            if (categories != null) {
                for (AdminCategoryResponse category : categories) {
                    adminListView.getItems().add(makeCategoryText(category));
                }
            }

            messageLabel.setText("Categories loaded");

        } catch (Exception e) {
            messageLabel.setText("Could not load categories");
        }
    }

    @FXML
    private void handleApproveAd() {
        if (!checkSection("Pending Advertisements")) {
            return;
        }

        changeAdvertisementStatus("approve");
    }

    @FXML
    private void handleRejectAd() {
        if (!checkSection("Pending Advertisements")) {
            return;
        }

        changeAdvertisementStatus("reject");
    }

    @FXML
    private void handleDeleteAd() {
        if (!checkSection("Pending Advertisements")) {
            return;
        }

        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        try {
            ApiResponse response = apiClient.delete("/api/admin/advertisements/" + selectedId, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            messageLabel.setText("Advertisement deleted");
            loadPendingAdvertisements();

        } catch (Exception e) {
            messageLabel.setText("Delete advertisement failed");
        }
    }

    private void changeAdvertisementStatus(String action) {
        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        try {
            String note = noteField.getText().trim();
            AdminReviewRequest request = new AdminReviewRequest(note);
            String json = gson.toJson(request);

            ApiResponse response = apiClient.put("/api/admin/advertisements/" + selectedId + "/" + action, json, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            if (action.equals("approve")) {
                messageLabel.setText("Advertisement approved");
            } else {
                messageLabel.setText("Advertisement rejected");
            }

            loadPendingAdvertisements();

        } catch (Exception e) {
            messageLabel.setText("Advertisement action failed");
        }
    }

    @FXML
    private void handleBlockUser() {
        if (!checkSection("Users")) {
            return;
        }

        changeUserStatus("block");
    }

    @FXML
    private void handleActivateUser() {
        if (!checkSection("Users")) {
            return;
        }

        changeUserStatus("activate");
    }

    private void changeUserStatus(String action) {
        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        try {
            ApiResponse response = apiClient.put("/api/admin/users/" + selectedId + "/" + action, "{}", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            if (action.equals("block")) {
                messageLabel.setText("User blocked");
            } else {
                messageLabel.setText("User activated");
            }

            loadUsers();

        } catch (Exception e) {
            messageLabel.setText("User action failed");
        }
    }

    @FXML
    private void handleAddCategory() {
        if (!checkSection("Categories")) {
            return;
        }

        String categoryName = categoryNameField.getText().trim();

        if (categoryName.isBlank()) {
            messageLabel.setText("Category name is required");
            return;
        }

        try {
            AdminCategoryRequest request = new AdminCategoryRequest(categoryName);
            String json = gson.toJson(request);

            ApiResponse response = apiClient.post("/api/admin/categories", json, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            categoryNameField.clear();
            messageLabel.setText("Category added");
            loadCategories();

        } catch (Exception e) {
            messageLabel.setText("Add category failed");
        }
    }

    @FXML
    private void handleEditCategory() {
        if (!checkSection("Categories")) {
            return;
        }

        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        String categoryName = categoryNameField.getText().trim();

        if (categoryName.isBlank()) {
            messageLabel.setText("Category name is required");
            return;
        }

        try {
            AdminCategoryRequest request = new AdminCategoryRequest(categoryName);
            String json = gson.toJson(request);

            ApiResponse response = apiClient.put("/api/admin/categories/" + selectedId, json, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            categoryNameField.clear();
            messageLabel.setText("Category updated");
            loadCategories();

        } catch (Exception e) {
            messageLabel.setText("Edit category failed");
        }
    }

    @FXML
    private void handleDeleteCategory() {
        if (!checkSection("Categories")) {
            return;
        }

        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        try {
            ApiResponse response = apiClient.delete("/api/admin/categories/" + selectedId, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            messageLabel.setText("Category deleted");
            loadCategories();

        } catch (Exception e) {
            messageLabel.setText("Delete category failed");
        }
    }

    @FXML
    private void handleBack() {
        SceneManager.showHomePage();
    }

    private boolean checkSection(String expectedSection) {
        String selectedSection = sectionComboBox.getValue();

        if (selectedSection == null || !selectedSection.equals(expectedSection)) {
            messageLabel.setText("This action is for " + expectedSection);
            return false;
        }

        return true;
    }

    private Integer getSelectedId() {
        String selectedItem = adminListView.getSelectionModel().getSelectedItem();

        if (selectedItem == null) {
            messageLabel.setText("Please select an item first");
            return null;
        }

        try {
            String[] parts = selectedItem.split("\\|");
            return Integer.parseInt(parts[0].trim());

        } catch (Exception e) {
            messageLabel.setText("Selected item id is not valid");
            return null;
        }
    }

    private String makeAdvertisementText(AdvertisementListResponse advertisement) {
        return advertisement.getId() + " | " + safe(advertisement.getTitle()) + " | " + advertisement.getPrice() + " | " + safe(advertisement.getCityName()) + " | " + safe(advertisement.getCategoryName()) + " | " + safe(advertisement.getItemCondition()) + " | " + safe(advertisement.getStatus());
    }

    private String makeUserText(AdminUserResponse user) {
        return user.getId() + " | " + safe(user.getUsername()) + " | " + safe(user.getFullName()) + " | " + safe(user.getRole()) + " | " + safe(user.getStatus()) + " | " + safe(user.getEmail());
    }

    private String makeCategoryText(AdminCategoryResponse category) {
        return category.getId() + " | " + safe(category.getName()) + " | " + safe(category.getStatus());
    }

    private String safe(String value) {
        if (value == null) {
            return "";
        }

        return value;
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