package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.dto.LoginResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.example.secondhandfx.usersession.UserSession;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.HashMap;
import java.util.Map;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isBlank() || password.isBlank()) {
            messageLabel.setText("Username and password are required");
            return;
        }

        try {
            Map<String, String> request = new HashMap<>();
            request.put("username", username);
            request.put("password", password);

            String jsonBody = gson.toJson(request);

            String responseBody = apiClient.post("/api/auth/login", jsonBody);

            LoginResponse response = gson.fromJson(responseBody, LoginResponse.class);

            if (response == null) {
                messageLabel.setText("Login failed");
                return;
            }

            if (response.getToken() == null) {
                messageLabel.setText("Login failed");
                return;
            }

            UserSession.login(
                    response.getUserId(),
                    response.getUsername(),
                    response.getRole(),
                    response.getToken()
            );

            if (UserSession.isAdmin()) {
                messageLabel.setText("Admin login successful");
            } else {
                messageLabel.setText("Login successful");
            }

        } catch (Exception e) {
            messageLabel.setText("Backend is not available or login failed");
        }
    }

    @FXML
    private void handleGoToRegister() {
        SceneManager.showRegisterPage();
    }
}