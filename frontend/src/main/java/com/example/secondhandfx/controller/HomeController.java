package com.example.secondhandfx.controller;

import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HomeController {

    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {
        if (!UserSession.isLoggedIn()) {
            SceneManager.showLoginPage();
            return;
        }

        String roleText = UserSession.isAdmin() ? " (admin)" : "";
        welcomeLabel.setText("Welcome, " + UserSession.getUsername() + roleText);
    }

    @FXML
    private void handleCreateAdvertisement() {
        SceneManager.showCreateAdvertisementPage();
    }

    @FXML
    private void handleLogout() {
        UserSession.logout();
        SceneManager.showLoginPage();
    }
}
