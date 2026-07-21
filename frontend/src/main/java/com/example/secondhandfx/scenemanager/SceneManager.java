package com.example.secondhandfx.scenemanager;

import com.example.secondhandfx.usersession.UserSession;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static Stage mainStage;
    private static Integer selectedAdvertisementId;
    private static Integer selectedConversationId;
    private static String advertisementDetailsSource = "HOME";

    public static void setStage(Stage stage) {
        mainStage = stage;
    }

    public static Integer getSelectedAdvertisementId() {
        return selectedAdvertisementId;
    }

    public static Integer getSelectedConversationId() {
        return selectedConversationId;
    }

    public static String getAdvertisementDetailsSource() {
        return advertisementDetailsSource;
    }

    public static void showLoginPage() {
        loadPage("/fxml/login.fxml", "Login", 800, 600);
    }

    public static void showRegisterPage() {
        loadPage("/fxml/register.fxml", "Register", 800, 650);
    }

    public static void showHomePage() {
        loadPage("/fxml/home.fxml", "Secondhand - Home", 1000, 720);
    }

    public static void showCreateAdvertisementPage() {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }

        loadPage("/fxml/create_advertisement.fxml", "New Advertisement", 900, 700);
    }

    public static void showMyAdvertisementsPage() {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }

        loadPage("/fxml/my_advertisements.fxml", "My Advertisements", 950, 700);
    }

    public static void showEditAdvertisementPage(Integer advertisementId) {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }

        selectedAdvertisementId = advertisementId;
        loadPage("/fxml/edit_advertisement.fxml", "Edit Advertisement", 950, 720);
    }

    public static void showAdvertisementDetailsPage(Integer advertisementId) {
        selectedAdvertisementId = advertisementId;
        advertisementDetailsSource = "HOME";
        loadPage("/fxml/advertisement_details.fxml", "Advertisement Details", 1100, 760);
    }

    public static void showMyAdvertisementDetailsPage(Integer advertisementId) {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }

        selectedAdvertisementId = advertisementId;
        advertisementDetailsSource = "MY_ADVERTISEMENTS";
        loadPage("/fxml/advertisement_details.fxml", "Advertisement Details", 1100, 760);
    }

    public static void showFavoriteAdvertisementDetailsPage(Integer advertisementId) {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }

        selectedAdvertisementId = advertisementId;
        advertisementDetailsSource = "FAVORITES";
        loadPage("/fxml/advertisement_details.fxml", "Advertisement Details", 1100, 760);
    }

    public static void showFavoritesPage() {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }

        loadPage("/fxml/favorites.fxml", "My Favorites", 950, 700);
    }

    public static void showConversationsPage() {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }

        loadPage("/fxml/conversations.fxml", "My Conversations", 950, 700);
    }

    public static void showChatPage(Integer conversationId) {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }

        selectedConversationId = conversationId;
        loadPage("/fxml/chat.fxml", "Conversation", 900, 700);
    }

    public static void showAdminPanelPage() {
        if (!UserSession.isAdmin()) {
            showHomePage();
            return;
        }

        loadPage("/fxml/admin_panel.fxml", "Admin Panel", 1000, 760);
    }

    private static void loadPage(String fxmlPath, String title, int width, int height) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxmlPath));
            Parent root = loader.load();

            Scene scene = new Scene(root, width, height);
            scene.getStylesheets().add(SceneManager.class.getResource("/style/style.css").toExternalForm());

            mainStage.setTitle(title);
            mainStage.setScene(scene);
            mainStage.show();

        } catch (Exception e) {
            throw new RuntimeException("Could not load page: " + fxmlPath, e);
        }
    }
}