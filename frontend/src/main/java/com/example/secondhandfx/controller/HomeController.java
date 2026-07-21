package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.AdvertisementListResponse;
import com.example.secondhandfx.dto.CategoryResponse;
import com.example.secondhandfx.dto.CityResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class HomeController {

    @FXML private Label welcomeLabel;
    @FXML private Button loginButton;
    @FXML private Button logoutButton;
    @FXML private Button myAdsButton;
    @FXML private Button postAdButton;
    @FXML private Button favoritesButton;
    @FXML private Button conversationsButton;
    @FXML private Button adminPanelButton;
    @FXML private TextField keywordField;
    @FXML private ComboBox<CategoryResponse> categoryComboBox;
    @FXML private ComboBox<CityResponse> cityComboBox;
    @FXML private TextField minPriceField;
    @FXML private TextField maxPriceField;
    @FXML private ComboBox<String> conditionComboBox;
    @FXML private ComboBox<String> sortComboBox;
    @FXML private ListView<AdvertisementListResponse> advertisementsListView;
    @FXML private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void initialize() {
        showWelcomeText();
        updateLoginButtons();
        updateRoleButtons();
        fillConditionBox();
        fillSortBox();
        loadCategories();
        loadCities();
        loadAdvertisements();
    }

    private void showWelcomeText() {
        if (UserSession.isLoggedIn()) {
            welcomeLabel.setText("Welcome, " + UserSession.getUsername());
        } else {
            welcomeLabel.setText("");
        }
    }

    private void updateLoginButtons() {
        if (UserSession.isLoggedIn()) {
            loginButton.setVisible(false);
            logoutButton.setVisible(true);
        } else {
            loginButton.setVisible(true);
            logoutButton.setVisible(false);
        }
    }

    private void updateRoleButtons() {
        if (!UserSession.isLoggedIn()) {
            myAdsButton.setVisible(false); myAdsButton.setManaged(false);
            postAdButton.setVisible(false); postAdButton.setManaged(false);
            favoritesButton.setVisible(false); favoritesButton.setManaged(false);
            conversationsButton.setVisible(false); conversationsButton.setManaged(false);
            adminPanelButton.setVisible(false); adminPanelButton.setManaged(false);
            return;
        }

        if (UserSession.isAdmin()) {
            myAdsButton.setVisible(false); myAdsButton.setManaged(false);
            postAdButton.setVisible(false); postAdButton.setManaged(false);
            favoritesButton.setVisible(false); favoritesButton.setManaged(false);
            conversationsButton.setVisible(false); conversationsButton.setManaged(false);
            adminPanelButton.setVisible(true); adminPanelButton.setManaged(true);
        } else {
            myAdsButton.setVisible(true); myAdsButton.setManaged(true);
            postAdButton.setVisible(true); postAdButton.setManaged(true);
            favoritesButton.setVisible(true); favoritesButton.setManaged(true);
            conversationsButton.setVisible(true); conversationsButton.setManaged(true);
            adminPanelButton.setVisible(false); adminPanelButton.setManaged(false);
        }
    }

    private void fillConditionBox() {
        conditionComboBox.getItems().add("All");
        conditionComboBox.getItems().add("NEW");
        conditionComboBox.getItems().add("LIKE_NEW");
        conditionComboBox.getItems().add("USED");
        conditionComboBox.getItems().add("DAMAGED");
        conditionComboBox.getItems().add("NEEDS_REPAIR");

        conditionComboBox.setValue("All");
    }

    private void fillSortBox() {
        sortComboBox.getItems().add("Newest");
        sortComboBox.getItems().add("Cheapest");
        sortComboBox.getItems().add("Most Expensive");

        sortComboBox.setValue("Newest");
    }

    private void loadCategories() {
        try {
            ApiResponse response = apiClient.get("/api/categories");

            if (!response.isSuccess()) {
                messageLabel.setText("Could not load categories");
                return;
            }

            CategoryResponse[] categories = gson.fromJson(response.getBody(), CategoryResponse[].class);

            categoryComboBox.getItems().clear();
            categoryComboBox.getItems().add(new CategoryResponse(null, "All Categories"));

            if (categories != null) {
                for (CategoryResponse category : categories) {
                    categoryComboBox.getItems().add(category);
                }
            }

            categoryComboBox.setValue(categoryComboBox.getItems().get(0));

        } catch (Exception e) {
            messageLabel.setText("Could not load categories");
        }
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
            cityComboBox.getItems().add(new CityResponse(null, "All Cities"));

            if (cities != null) {
                for (CityResponse city : cities) {
                    cityComboBox.getItems().add(city);
                }
            }

            cityComboBox.setValue(cityComboBox.getItems().get(0));

        } catch (Exception e) {
            messageLabel.setText("Could not load cities");
        }
    }

    private void loadAdvertisements() {
        try {
            ApiResponse response = apiClient.get("/api/advertisements");

            if (!response.isSuccess()) {
                messageLabel.setText("Could not load advertisements");
                return;
            }

            showAdvertisements(response.getBody());

            messageLabel.setText("Advertisements loaded");

        } catch (Exception e) {
            messageLabel.setText("Backend is not available");
        }
    }

    private void showAdvertisements(String responseBody) {
        AdvertisementListResponse[] advertisements = gson.fromJson(responseBody, AdvertisementListResponse[].class);

        advertisementsListView.getItems().clear();

        if (advertisements != null) {
            for (AdvertisementListResponse advertisement : advertisements) {
                advertisementsListView.getItems().add(advertisement);
            }
        }
    }

    @FXML
    private void handleSearch() {
        try {
            String path = buildSearchPath();

            ApiResponse response = apiClient.get(path);

            if (!response.isSuccess()) {
                messageLabel.setText("Search failed");
                return;
            }

            showAdvertisements(response.getBody());

            messageLabel.setText("Search completed");

        } catch (NumberFormatException e) {
            messageLabel.setText("Price must be a valid number");

        } catch (Exception e) {
            messageLabel.setText("Search failed");
        }
    }

    private String buildSearchPath() {
        String query = "";

        String keyword = keywordField.getText().trim();

        if (!keyword.isBlank()) {
            query = addParameter(query, "keyword", keyword);
        }

        CategoryResponse category = categoryComboBox.getValue();

        if (category != null && category.getId() != null) {
            query = addParameter(query, "categoryId", category.getId().toString());
        }

        CityResponse city = cityComboBox.getValue();

        if (city != null && city.getId() != null) {
            query = addParameter(query, "cityId", city.getId().toString());
        }

        String minPrice = minPriceField.getText().trim();

        if (!minPrice.isBlank()) {
            long value = Long.parseLong(minPrice);

            if (value < 0) {
                throw new NumberFormatException();
            }

            query = addParameter(query, "minPrice", minPrice);
        }

        String maxPrice = maxPriceField.getText().trim();

        if (!maxPrice.isBlank()) {
            long value = Long.parseLong(maxPrice);

            if (value < 0) {
                throw new NumberFormatException();
            }

            query = addParameter(query, "maxPrice", maxPrice);
        }

        String condition = conditionComboBox.getValue();

        if (condition != null && !condition.equals("All")) {
            query = addParameter(query, "itemCondition", condition);
        }

        String sort = getSortValue();

        if (!sort.isBlank()) {
            query = addParameter(query, "sort", sort);
        }

        if (query.isBlank()) {
            return "/api/advertisements/search";
        }

        return "/api/advertisements/search?" + query;
    }

    private String addParameter(String query, String name, String value) {
        String encodedValue = URLEncoder.encode(value, StandardCharsets.UTF_8);

        if (query.isBlank()) {
            return name + "=" + encodedValue;
        }

        return query + "&" + name + "=" + encodedValue;
    }

    private String getSortValue() {
        String selectedSort = sortComboBox.getValue();

        if (selectedSort == null) {
            return "";
        }

        if (selectedSort.equals("Cheapest")) {
            return "price_asc";
        }

        if (selectedSort.equals("Most Expensive")) {
            return "price_desc";
        }

        return "";
    }

    @FXML
    private void handleClear() {
        keywordField.clear();
        minPriceField.clear();
        maxPriceField.clear();

        if (!categoryComboBox.getItems().isEmpty()) {
            categoryComboBox.setValue(categoryComboBox.getItems().get(0));
        }

        if (!cityComboBox.getItems().isEmpty()) {
            cityComboBox.setValue(cityComboBox.getItems().get(0));
        }

        conditionComboBox.setValue("All");
        sortComboBox.setValue("Newest");

        loadAdvertisements();
    }

    @FXML
    private void handleRefresh() {
        loadAdvertisements();
    }

    @FXML
    private void handleViewDetails() {
        AdvertisementListResponse selectedAd = advertisementsListView.getSelectionModel().getSelectedItem();

        if (selectedAd == null) {
            messageLabel.setText("Please select an advertisement first");
            return;
        }

        messageLabel.setText("Selected advertisement id: " + selectedAd.getId());
        SceneManager.showAdvertisementDetailsPage(selectedAd.getId());
    }

    @FXML
    private void handleCreateAd() {
        if (!UserSession.isLoggedIn()) {
            messageLabel.setText("Please login first to post an advertisement");
            return;
        }

        if (UserSession.isAdmin()) {
            messageLabel.setText("Admins can't post ads");
            return;
        }

        SceneManager.showCreateAdvertisementPage();
    }

    @FXML
    private void handleMyAds() {
        if (!UserSession.isLoggedIn()) {
            messageLabel.setText("Please login first to view your advertisements");
            return;
        }

        if (UserSession.isAdmin()) {
            messageLabel.setText("Admins can't use My Ads");
            return;
        }

        SceneManager.showMyAdvertisementsPage();
    }

    @FXML
    private void handleFavorites() {
        if (!UserSession.isLoggedIn()) {
            messageLabel.setText("Please login first to use favorites");
            return;
        }

        if (UserSession.isAdmin()) {
            messageLabel.setText("Admins can't use favorites");
            return;
        }

        SceneManager.showFavoritesPage();
    }

    @FXML
    private void handleConversations() {
        if (!UserSession.isLoggedIn()) {
            messageLabel.setText("Please login first to view your conversations");
            return;
        }

        if (UserSession.isAdmin()) {
            messageLabel.setText("Admins can't view conversations");
            return;
        }

        SceneManager.showConversationsPage();
    }

    @FXML
    private void handleAdminPanel() {
        if (!UserSession.isLoggedIn()) {
            messageLabel.setText("Please login first to open admin panel");
            return;
        }

        if (!UserSession.isAdmin()) {
            messageLabel.setText("Only admin can open admin panel");
            return;
        }

        SceneManager.showAdminPanelPage();
    }

    @FXML
    private void handleLoginPage() {
        SceneManager.showLoginPage();
    }

    @FXML
    private void handleLogout() {
        UserSession.logout();
        showWelcomeText();
        updateLoginButtons();
        updateRoleButtons();
        loadAdvertisements();
        messageLabel.setText("Logged out successfully");
    }
}