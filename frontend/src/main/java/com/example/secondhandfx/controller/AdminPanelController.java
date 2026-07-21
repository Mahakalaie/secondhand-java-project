package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.api.ApiSettings;
import com.example.secondhandfx.dto.AdminCategoryRequest;
import com.example.secondhandfx.dto.AdminCategoryResponse;
import com.example.secondhandfx.dto.AdminReviewRequest;
import com.example.secondhandfx.dto.AdminUserResponse;
import com.example.secondhandfx.dto.AdvertisementAttributeResponse;
import com.example.secondhandfx.dto.AdvertisementDetailsResponse;
import com.example.secondhandfx.dto.AdvertisementListResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class AdminPanelController {

    @FXML private ComboBox<String> sectionComboBox;
    @FXML private TextField noteField;
    @FXML private TextField categoryNameField;
    @FXML private ListView<String> adminListView;
    @FXML private Label messageLabel;
    @FXML private VBox advertisementDetailsBox;
    @FXML private Label adTitleLabel;
    @FXML private Label adPriceLabel;
    @FXML private Label adInfoLabel;
    @FXML private Label adSellerLabel;
    @FXML private Label adDescriptionLabel;
    @FXML private Label adImageCounterLabel;
    @FXML private VBox adAttributesBox;
    @FXML private ImageView adImageView;
    @FXML private Button previousImageButton;
    @FXML private Button nextImageButton;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    private List<String> imageUrls;
    private int currentImageIndex;

    @FXML
    private void initialize() {
        fillSectionBox();
        hideAdvertisementDetails();

        adImageView.setFitWidth(400.0);
        adImageView.setFitHeight(260.0);
        adImageView.setPreserveRatio(true);

        if (!UserSession.isAdmin()) {
            messageLabel.setText("Only admin can use this page");
            return;
        }

        loadSelectedSection();
    }

    private void fillSectionBox() {
        sectionComboBox.getItems().add("Pending Advertisements");
        sectionComboBox.getItems().add("All Advertisements");
        sectionComboBox.getItems().add("Users");
        sectionComboBox.getItems().add("Categories");
        sectionComboBox.setValue("Pending Advertisements");
    }

    @FXML
    private void handleLoad() {
        hideAdvertisementDetails();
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
        } else if (section.equals("All Advertisements")) {
            loadAllAdvertisements();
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
            showAdvertisements(advertisements);
            messageLabel.setText("Pending advertisements loaded");

        } catch (Exception e) {
            messageLabel.setText("Could not load pending advertisements");
        }
    }

    private void loadAllAdvertisements() {
        try {
            ApiResponse response = apiClient.get("/api/admin/advertisements", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            AdvertisementListResponse[] advertisements = gson.fromJson(response.getBody(), AdvertisementListResponse[].class);
            showAdvertisements(advertisements);
            messageLabel.setText("All advertisements loaded");

        } catch (Exception e) {
            messageLabel.setText("Could not load advertisements");
        }
    }

    private void showAdvertisements(AdvertisementListResponse[] advertisements) {
        adminListView.getItems().clear();

        if (advertisements != null) {
            for (AdvertisementListResponse advertisement : advertisements) {
                adminListView.getItems().add(makeAdvertisementText(advertisement));
            }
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
    private void handleViewAdDetails() {
        if (!isAdvertisementSection()) {
            messageLabel.setText("This action is for advertisements");
            return;
        }

        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        try {
            ApiResponse response = apiClient.get("/api/admin/advertisements/" + selectedId, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            AdvertisementDetailsResponse advertisement = gson.fromJson(response.getBody(), AdvertisementDetailsResponse.class);
            showAdvertisementDetails(advertisement);
            messageLabel.setText("Advertisement details loaded");

        } catch (Exception e) {
            messageLabel.setText("Could not load advertisement details");
        }
    }

    private void showAdvertisementDetails(AdvertisementDetailsResponse advertisement) {
        if (advertisement == null) {
            return;
        }

        setManagedVisible(advertisementDetailsBox, true);

        adTitleLabel.setText(safe(advertisement.getTitle()));
        adPriceLabel.setText("Price: " + advertisement.getPrice());
        adInfoLabel.setText("Category: " + safe(advertisement.getCategoryName()) + " | City: " + safe(advertisement.getCityName()) + " | Condition: " + safe(advertisement.getItemCondition()) + " | Status: " + safe(advertisement.getStatus()));
        adSellerLabel.setText("Seller: " + safe(advertisement.getSellerUsername()) + " | Created at: " + safe(formatSentAt(advertisement.getCreatedAt())));
        adDescriptionLabel.setText(safe(advertisement.getDescription()));

        adAttributesBox.getChildren().clear();

        List<AdvertisementAttributeResponse> attributes = advertisement.getAttributes();

        if (attributes == null || attributes.isEmpty()) {
            adAttributesBox.getChildren().add(new Label("No extra specifications"));
        } else {
            for (AdvertisementAttributeResponse attribute : attributes) {
                Label label = new Label(attribute.getAttributeName() + ": " + attribute.getAttributeValue());
                label.setWrapText(true);
                adAttributesBox.getChildren().add(label);
            }
        }

        imageUrls = advertisement.getImageUrls();
        currentImageIndex = 0;
        showCurrentImage();
    }

    private void showCurrentImage() {
        if (imageUrls == null || imageUrls.isEmpty()) {
            adImageView.setImage(null);
            adImageCounterLabel.setText("No images available");
            setManagedVisible(previousImageButton, false);
            setManagedVisible(nextImageButton, false);
            return;
        }

        if (currentImageIndex < 0) {
            currentImageIndex = 0;
        }

        if (currentImageIndex >= imageUrls.size()) {
            currentImageIndex = 0;
        }

        String imageUrl = resolveImageUrl(imageUrls.get(currentImageIndex));

        try {
            adImageView.setImage(new Image(imageUrl, true));
            adImageCounterLabel.setText((currentImageIndex + 1) + " / " + imageUrls.size());
        } catch (Exception e) {
            adImageView.setImage(null);
            adImageCounterLabel.setText("Could not load image");
        }

        boolean multipleImages = imageUrls.size() > 1;

        setManagedVisible(previousImageButton, multipleImages);
        setManagedVisible(nextImageButton, multipleImages);
    }

    @FXML
    private void handlePreviousImage() {
        if (imageUrls == null || imageUrls.isEmpty()) {
            return;
        }

        currentImageIndex = (currentImageIndex - 1 + imageUrls.size()) % imageUrls.size();
        showCurrentImage();
    }

    @FXML
    private void handleNextImage() {
        if (imageUrls == null || imageUrls.isEmpty()) {
            return;
        }

        currentImageIndex = (currentImageIndex + 1) % imageUrls.size();
        showCurrentImage();
    }

    @FXML
    private void handleApproveAd() {
        if (!checkSection("Pending Advertisements")) {
            return;
        }

        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        changeAdvertisementStatus("approve", selectedId);
    }

    @FXML
    private void handleRejectAd() {
        if (!checkSection("Pending Advertisements")) {
            return;
        }

        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        if (!showConfirmation("Reject Advertisement", "Are you sure you want to reject this advertisement?")) {
            return;
        }

        changeAdvertisementStatus("reject", selectedId);
    }

    @FXML
    private void handleDeleteAd() {
        if (!isAdvertisementSection()) {
            messageLabel.setText("This action is for advertisements");
            return;
        }

        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        if (!showConfirmation("Delete Advertisement", "Are you sure you want to delete this advertisement?")) {
            return;
        }

        try {
            String note = noteField.getText().trim();
            AdminReviewRequest request = new AdminReviewRequest(note);
            String json = gson.toJson(request);
            ApiResponse response = apiClient.delete("/api/admin/advertisements/" + selectedId, json, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            noteField.clear();
            hideAdvertisementDetails();
            loadSelectedSection();
            messageLabel.setText("Advertisement deleted");

        } catch (Exception e) {
            messageLabel.setText("Delete advertisement failed");
        }
    }

    private void changeAdvertisementStatus(String action, Integer selectedId) {
        try {
            String note = noteField.getText().trim();
            AdminReviewRequest request = new AdminReviewRequest(note);
            String json = gson.toJson(request);
            ApiResponse response = apiClient.put("/api/admin/advertisements/" + selectedId + "/" + action, json, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            noteField.clear();
            hideAdvertisementDetails();
            loadPendingAdvertisements();

            if (action.equals("approve")) {
                messageLabel.setText("Advertisement approved");
            } else {
                messageLabel.setText("Advertisement rejected");
            }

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

            loadUsers();

            if (action.equals("block")) {
                messageLabel.setText("User blocked");
            } else {
                messageLabel.setText("User activated");
            }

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
            loadCategories();
            messageLabel.setText("Category added");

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
            loadCategories();
            messageLabel.setText("Category updated");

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

        if (!showConfirmation("Inactivate Category", "Are you sure you want to inactivate this category?")) {
            return;
        }

        try {
            ApiResponse response = apiClient.delete("/api/admin/categories/" + selectedId, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            loadCategories();
            messageLabel.setText("Category inactivated");

        } catch (Exception e) {
            messageLabel.setText("Inactivate category failed");
        }
    }

    @FXML
    private void handleActivateCategory() {
        if (!checkSection("Categories")) {
            return;
        }

        Integer selectedId = getSelectedId();

        if (selectedId == null) {
            return;
        }

        try {
            ApiResponse response = apiClient.put("/api/admin/categories/" + selectedId + "/activate", "{}", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            loadCategories();
            messageLabel.setText("Category activated");

        } catch (Exception e) {
            messageLabel.setText("Activate category failed");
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

    private boolean isAdvertisementSection() {
        String selectedSection = sectionComboBox.getValue();

        if (selectedSection == null) {
            return false;
        }

        return selectedSection.equals("Pending Advertisements") || selectedSection.equals("All Advertisements");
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

    private boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(message);
        alert.setContentText("This action will change stored data.");

        Optional<ButtonType> result = alert.showAndWait();

        return result.isPresent() && result.get() == ButtonType.OK;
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

    private void hideAdvertisementDetails() {
        imageUrls = null;
        currentImageIndex = 0;
        adImageView.setImage(null);
        adAttributesBox.getChildren().clear();

        setManagedVisible(advertisementDetailsBox, false);
        setManagedVisible(previousImageButton, false);
        setManagedVisible(nextImageButton, false);
    }

    private String resolveImageUrl(String imageUrl) {
        if (imageUrl == null || imageUrl.isBlank()) {
            return "";
        }

        String trimmed = imageUrl.trim();

        if (trimmed.startsWith("http://") || trimmed.startsWith("https://") || trimmed.startsWith("file:")) {
            return trimmed;
        }

        if (trimmed.startsWith("/")) {
            return ApiSettings.BASE_URL + trimmed;
        }

        try {
            return Path.of(trimmed).toUri().toString();
        } catch (Exception e) {
            return trimmed;
        }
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

    private void setManagedVisible(javafx.scene.Node node, boolean visible) {
        if (node == null) {
            return;
        }

        node.setVisible(visible);
        node.setManaged(visible);
    }

    private String safe(String value) {
        if (value == null || value.isBlank()) {
            return "-";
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