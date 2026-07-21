package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.ErrorResponse;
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

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        String errorMessage = "";

        if (username.isBlank()) {
            errorMessage = errorMessage + "Username is required\n";
        }

        if (password.isBlank()) {
            errorMessage = errorMessage + "Password is required\n";
        }

        if (!errorMessage.isBlank()) {
            messageLabel.setText(errorMessage.trim());
            return;
        }

        try {
            Map<String, String> request = new HashMap<>();
            request.put("username", username);
            request.put("password", password);

            String jsonBody = gson.toJson(request);

            ApiResponse response = apiClient.post("/api/auth/login", jsonBody);

            if (response.isSuccess()) {
                LoginResponse loginResponse = gson.fromJson(response.getBody(), LoginResponse.class);

                if (loginResponse == null || loginResponse.getToken() == null) {
                    messageLabel.setText("Login failed");
                    return;
                }

                UserSession.login(loginResponse.getUserId(), loginResponse.getUsername(), loginResponse.getRole(), loginResponse.getToken());

                if (UserSession.isAdmin()) {
                    SceneManager.showAdminPanelPage();
                } else {
                    SceneManager.showHomePage();
                }

            } else {
                showError(response);
            }

        } catch (Exception e) {
            messageLabel.setText("Backend is not available or login failed");
        }
    }

    @FXML
    private void handleGoToRegister() {
        SceneManager.showRegisterPage();
    }

    private void showError(ApiResponse response) {
        try {
            ErrorResponse errorResponse = gson.fromJson(response.getBody(), ErrorResponse.class);

            if (errorResponse != null) {
                messageLabel.setText(errorResponse.toDisplayText());
            } else {
                messageLabel.setText("Login failed");
            }

        } catch (Exception e) {
            messageLabel.setText("Login failed");
        }
    }
}