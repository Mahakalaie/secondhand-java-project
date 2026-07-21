package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.api.ApiSettings;
import com.example.secondhandfx.dto.AdvertisementAttributeResponse;
import com.example.secondhandfx.dto.AdvertisementDetailsResponse;
import com.example.secondhandfx.dto.ConversationResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.dto.SellerRatingSummaryResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class AdvertisementDetailsController {

    @FXML private Label titleLabel;
    @FXML private Label priceLabel;
    @FXML private Label categoryLabel;
    @FXML private Label cityLabel;
    @FXML private Label statusLabel;
    @FXML private Label createdAtLabel;
    @FXML private Label sellerLabel;
    @FXML private Label conditionLabel;
    @FXML private Label descriptionLabel;
    @FXML private Label imageCounterLabel;
    @FXML private Label sellerRatingLabel;
    @FXML private Label messageLabel;
    @FXML private VBox attributesContainer;
    @FXML private VBox ownerActionsBox;
    @FXML private VBox visitorActionsBox;
    @FXML private VBox ratingBox;
    @FXML private Button previousImageButton;
    @FXML private Button nextImageButton;
    @FXML private Button favoriteButton;
    @FXML private ImageView imageView;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    private AdvertisementDetailsResponse advertisementDetails;
    private SellerRatingSummaryResponse sellerRatingSummary;
    private List<String> imageUrls;
    private int currentImageIndex;

    @FXML
    private void initialize() {
        setManagedVisible(ownerActionsBox, false);
        setManagedVisible(visitorActionsBox, false);
        setManagedVisible(ratingBox, false);
        setManagedVisible(previousImageButton, false);
        setManagedVisible(nextImageButton, false);

        imageView.setPreserveRatio(true);
        imageView.setFitWidth(420.0);
        imageView.setFitHeight(300.0);

        loadAdvertisementDetails();
    }

    private void loadAdvertisementDetails() {
        Integer advertisementId = SceneManager.getSelectedAdvertisementId();

        if (advertisementId == null) {
            messageLabel.setText("Advertisement not selected");
            return;
        }

        try {
            ApiResponse response;

            if (SceneManager.getAdvertisementDetailsSource().equals("MY_ADVERTISEMENTS")) {
                response = apiClient.get("/api/advertisements/" + advertisementId + "/edit", UserSession.getToken());
            } else {
                response = apiClient.get("/api/advertisements/" + advertisementId);
            }

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            advertisementDetails = gson.fromJson(response.getBody(), AdvertisementDetailsResponse.class);
            imageUrls = advertisementDetails.getImageUrls();
            currentImageIndex = 0;

            showAdvertisementData();
            loadSellerRatingSummary();
            configureActionButtons();
            showCurrentImage();

        } catch (Exception e) {
            messageLabel.setText("Could not load advertisement details");
        }
    }

    private void loadSellerRatingSummary() {
        if (advertisementDetails == null || advertisementDetails.getSellerId() == null) {
            sellerRatingLabel.setText("Seller rating: not available");
            return;
        }

        try {
            ApiResponse response = apiClient.get("/api/seller-ratings/sellers/" + advertisementDetails.getSellerId() + "/summary");

            if (!response.isSuccess()) {
                sellerRatingLabel.setText("Seller rating: not available");
                return;
            }

            sellerRatingSummary = gson.fromJson(response.getBody(), SellerRatingSummaryResponse.class);

            if (sellerRatingSummary == null) {
                sellerRatingLabel.setText("Seller rating: not available");
                return;
            }

            sellerRatingLabel.setText(String.format("Seller rating: %.1f / 5 (%d ratings)", sellerRatingSummary.getAverageRate(), sellerRatingSummary.getRatingCount()));

        } catch (Exception e) {
            sellerRatingLabel.setText("Seller rating: not available");
        }
    }

    private void showAdvertisementData() {
        if (advertisementDetails == null) {
            return;
        }

        titleLabel.setText(advertisementDetails.getTitle());
        priceLabel.setText(formatPrice(advertisementDetails.getPrice()));
        categoryLabel.setText("Category: " + safeText(advertisementDetails.getCategoryName()));
        cityLabel.setText("City: " + safeText(advertisementDetails.getCityName()));
        statusLabel.setText("Status: " + safeText(advertisementDetails.getStatus()));
        createdAtLabel.setText("Created at: " + safeText(formatSentAt(advertisementDetails.getCreatedAt())));
        sellerLabel.setText("Seller: " + safeText(advertisementDetails.getSellerUsername()));
        conditionLabel.setText("Condition: " + safeText(advertisementDetails.getItemCondition()));
        descriptionLabel.setText(safeText(advertisementDetails.getDescription()));

        attributesContainer.getChildren().clear();

        List<AdvertisementAttributeResponse> attributes = advertisementDetails.getAttributes();

        if (attributes != null && !attributes.isEmpty()) {
            for (AdvertisementAttributeResponse attribute : attributes) {
                Label label = new Label(attribute.getAttributeName() + ": " + attribute.getAttributeValue());
                label.setWrapText(true);
                attributesContainer.getChildren().add(label);
            }
        } else {
            attributesContainer.getChildren().add(new Label("No extra specifications"));
        }
    }

    private void configureActionButtons() {
        boolean loggedIn = UserSession.isLoggedIn();
        boolean isAdmin = UserSession.isAdmin();
        boolean isOwner = loggedIn && !isAdmin && advertisementDetails != null && advertisementDetails.getSellerId() != null && UserSession.getUserId() != null && UserSession.getUserId().equals(advertisementDetails.getSellerId());
        boolean showAnyUserActions = loggedIn && !isAdmin;

        setManagedVisible(ownerActionsBox, isOwner);
        setManagedVisible(visitorActionsBox, showAnyUserActions && !isOwner);
        setManagedVisible(ratingBox, showAnyUserActions && !isOwner);

        if (favoriteButton != null) {
            if (SceneManager.getAdvertisementDetailsSource().equals("FAVORITES")) {
                favoriteButton.setText("Remove from Favorites");
            } else {
                favoriteButton.setText("Add to Favorites");
            }
        }
    }

    private void showCurrentImage() {
        if (imageUrls == null || imageUrls.isEmpty()) {
            imageView.setImage(null);
            imageCounterLabel.setText("No images available");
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

        String imageUrl = imageUrls.get(currentImageIndex);
        String resolvedUrl = resolveImageUrl(imageUrl);

        try {
            imageView.setImage(new Image(resolvedUrl, true));
            imageCounterLabel.setText((currentImageIndex + 1) + " / " + imageUrls.size());
        } catch (Exception e) {
            imageView.setImage(null);
            imageCounterLabel.setText("Could not load image");
        }

        boolean multipleImages = imageUrls.size() > 1;

        setManagedVisible(previousImageButton, multipleImages);
        setManagedVisible(nextImageButton, multipleImages);
        previousImageButton.setDisable(!multipleImages);
        nextImageButton.setDisable(!multipleImages);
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
    private void handleBack() {
        String source = SceneManager.getAdvertisementDetailsSource();

        if (source.equals("MY_ADVERTISEMENTS")) {
            SceneManager.showMyAdvertisementsPage();
        } else if (source.equals("FAVORITES")) {
            SceneManager.showFavoritesPage();
        } else {
            SceneManager.showHomePage();
        }
    }

    @FXML
    private void handleEditAdvertisement() {
        if (advertisementDetails == null) {
            return;
        }

        SceneManager.showEditAdvertisementPage(advertisementDetails.getId());
    }

    @FXML
    private void handleMarkAsSold() {
        if (advertisementDetails == null) {
            return;
        }

        try {
            ApiResponse response = apiClient.put("/api/advertisements/" + advertisementDetails.getId() + "/sold", "{}", UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            SceneManager.showMyAdvertisementsPage();

        } catch (Exception e) {
            messageLabel.setText("Could not mark advertisement as sold");
        }
    }

    @FXML
    private void handleDeleteAdvertisement() {
        if (advertisementDetails == null) {
            return;
        }

        try {
            ApiResponse response = apiClient.delete("/api/advertisements/" + advertisementDetails.getId(), UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            SceneManager.showMyAdvertisementsPage();

        } catch (Exception e) {
            messageLabel.setText("Could not delete advertisement");
        }
    }

    @FXML
    private void handleStartConversation() {
        if (!UserSession.isLoggedIn()) {
            SceneManager.showLoginPage();
            return;
        }

        if (advertisementDetails == null) {
            messageLabel.setText("Advertisement not loaded");
            return;
        }

        if (UserSession.isAdmin()) {
            messageLabel.setText("Admins can't start conversations");
            return;
        }

        if (advertisementDetails.getSellerId() != null && UserSession.getUserId() != null && UserSession.getUserId().equals(advertisementDetails.getSellerId())) {
            messageLabel.setText("You can't start a conversation for your own advertisement");
            return;
        }

        TextInputDialog messageDialog = new TextInputDialog();
        messageDialog.setTitle("Start Conversation");
        messageDialog.setHeaderText("Send a message to " + safeText(advertisementDetails.getSellerUsername()) + " about \"" + safeText(advertisementDetails.getTitle()) + "\"");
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
            Map<String, Object> conversationPayload = Map.of("advertisementId", advertisementDetails.getId());
            String body = gson.toJson(conversationPayload);
            ApiResponse conversationResponse = apiClient.post("/api/conversations", body, UserSession.getToken());

            if (!conversationResponse.isSuccess()) {
                showError(conversationResponse);
                return;
            }

            ConversationResponse conversation = gson.fromJson(conversationResponse.getBody(), ConversationResponse.class);

            if (conversation == null || conversation.getId() == null) {
                messageLabel.setText("Could not start conversation");
                return;
            }

            Map<String, Object> messagePayload = Map.of("content", content);
            ApiResponse chatMessageResponse = apiClient.post("/api/conversations/" + conversation.getId() + "/chat-messages", gson.toJson(messagePayload), UserSession.getToken());

            if (!chatMessageResponse.isSuccess()) {
                showError(chatMessageResponse);
                return;
            }

            messageLabel.setText("Message sent to " + safeText(conversation.getCounterpartUsername()));

        } catch (Exception e) {
            messageLabel.setText("Could not start conversation");
        }
    }

    @FXML
    private void handleAddToFavorites() {
        if (!UserSession.isLoggedIn()) {
            SceneManager.showLoginPage();
            return;
        }

        if (advertisementDetails == null) {
            return;
        }

        try {
            if (SceneManager.getAdvertisementDetailsSource().equals("FAVORITES")) {
                ApiResponse response = apiClient.delete("/api/favorites/" + advertisementDetails.getId(), UserSession.getToken());

                if (!response.isSuccess()) {
                    showError(response);
                    return;
                }

                SceneManager.showFavoritesPage();
                return;
            }

            Map<String, Object> payload = Map.of("advertisementId", advertisementDetails.getId());
            String body = gson.toJson(payload);
            ApiResponse response = apiClient.post("/api/favorites", body, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            messageLabel.setText("Advertisement added to favorites");

        } catch (Exception e) {
            messageLabel.setText("Could not update favorites");
        }
    }

    @FXML
    private void handleRateSeller() {
        if (!UserSession.isLoggedIn()) {
            SceneManager.showLoginPage();
            return;
        }

        if (advertisementDetails == null) {
            return;
        }

        TextInputDialog rateDialog = new TextInputDialog();
        rateDialog.setTitle("Rate Seller");
        rateDialog.setHeaderText("Enter a rate between 1 and 5");
        rateDialog.setContentText("Rate:");

        Optional<String> rateResult = rateDialog.showAndWait();

        if (rateResult.isEmpty()) {
            return;
        }

        int rate;

        try {
            rate = Integer.parseInt(rateResult.get().trim());
        } catch (NumberFormatException e) {
            messageLabel.setText("Rate must be a number between 1 and 5");
            return;
        }

        if (rate < 1 || rate > 5) {
            messageLabel.setText("Rate must be between 1 and 5");
            return;
        }

        TextInputDialog commentDialog = new TextInputDialog();
        commentDialog.setTitle("Rate Seller");
        commentDialog.setHeaderText("Optional comment");
        commentDialog.setContentText("Comment:");

        Optional<String> commentResult = commentDialog.showAndWait();
        String comment = "";

        if (commentResult.isPresent()) {
            comment = commentResult.get().trim();
        }

        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("advertisementId", advertisementDetails.getId());
            payload.put("rate", rate);
            payload.put("comment", comment.isBlank() ? null : comment);

            String body = gson.toJson(payload);
            ApiResponse response = apiClient.post("/api/seller-ratings", body, UserSession.getToken());

            if (!response.isSuccess()) {
                showError(response);
                return;
            }

            messageLabel.setText("Seller rated successfully");
            loadSellerRatingSummary();

        } catch (Exception e) {
            messageLabel.setText("Could not rate seller");
        }
    }

    private String formatPrice(long price) {
        return "Price: " + price;
    }

    private String safeText(String value) {
        if (value == null || value.isBlank()) {
            return "-";
        }

        return value;
    }

    private String resolveImageUrl(String imageUrl) {
        if (imageUrl == null || imageUrl.isBlank()) {
            return "";
        }

        String trimmed = imageUrl.trim();

        if (trimmed.startsWith("http://") || trimmed.startsWith("https://") || trimmed.startsWith("file:")) {
            return trimmed;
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