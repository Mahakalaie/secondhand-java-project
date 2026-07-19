package com.example.secondhandfx.scenemanager;

import com.example.secondhandfx.usersession.UserSession;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static Stage mainStage;

    public static void setStage(Stage stage) {
        mainStage = stage;
    }

    public static void showLoginPage() {
        loadPage("/fxml/login.fxml", "Login", 800, 600);
    }

    public static void showRegisterPage() {
        loadPage("/fxml/register.fxml", "Register", 800, 650);
    }

    public static void showHomePage() {
        loadPage("/fxml/home.fxml", "Secondhand - Home", 900, 650);
    }

    public static void showCreateAdvertisementPage() {
        if (!UserSession.isLoggedIn()) {
            showLoginPage();
            return;
        }
        loadPage("/fxml/create_advertisement.fxml", "New Advertisement", 900, 700);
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