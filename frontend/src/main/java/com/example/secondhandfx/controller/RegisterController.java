package com.example.secondhandfx.controller;

import com.example.secondhandfx.api.ApiClient;
import com.example.secondhandfx.api.ApiResponse;
import com.example.secondhandfx.dto.ErrorResponse;
import com.example.secondhandfx.scenemanager.SceneManager;
import com.google.gson.Gson;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.util.HashMap;
import java.util.Map;

public class RegisterController {

    @FXML private TextField fullNameField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField phoneNumberField;
    @FXML private TextField emailField;
    @FXML private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void handleRegister() {
        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String phoneNumber = phoneNumberField.getText().trim();
        String email = emailField.getText().trim();

        String errorMessage = "";

        if (fullName.isBlank()) {
            errorMessage = errorMessage + "Full name is required\n";
        } else if (fullName.length() < 2) {
            errorMessage = errorMessage + "Full name must be at least 2 characters\n";
        }

        if (username.isBlank()) {
            errorMessage = errorMessage + "Username is required\n";
        } else if (username.length() < 2) {
            errorMessage = errorMessage + "Username must be at least 2 characters\n";
        }

        if (password.isBlank()) {
            errorMessage = errorMessage + "Password is required\n";
        } else if (password.length() < 8) {
            errorMessage = errorMessage + "Password must be at least 8 characters\n";
        }

        if (phoneNumber.isBlank()) {
            errorMessage = errorMessage + "Phone number is required\n";
        } else {
            if (phoneNumber.length() != 11) {
                errorMessage = errorMessage + "Phone number must have 11 digits\n";
            }

            if (!phoneNumber.startsWith("09")) {
                errorMessage = errorMessage + "Phone number must start with 09\n";
            }

            for (int i = 0; i < phoneNumber.length(); i++) {
                char ch = phoneNumber.charAt(i);

                if (!Character.isDigit(ch)) {
                    errorMessage = errorMessage + "Phone number must contain only digits\n";
                    break;
                }
            }
        }

        if (email.isBlank()) {
            errorMessage = errorMessage + "Email is required\n";
        } else if (!email.contains("@") || !email.contains(".")) {
            errorMessage = errorMessage + "Email format is not valid\n";
        }

        if (!errorMessage.isBlank()) {
            messageLabel.setText(errorMessage.trim());
            return;
        }

        try {
            Map<String, Object> request = new HashMap<>();
            request.put("fullName", fullName);
            request.put("username", username);
            request.put("password", password);
            request.put("phoneNumber", phoneNumber);
            request.put("email", email);

            String jsonBody = gson.toJson(request);

            ApiResponse response = apiClient.post("/api/auth/register", jsonBody);

            if (response.isSuccess()) {
                messageLabel.setText("Registration successful. Go back to login.");
            } else {
                showError(response);
            }

        } catch (Exception e) {
            messageLabel.setText("Backend is not available or registration failed");
        }
    }

    @FXML
    private void handleBackToLogin() {
        SceneManager.showLoginPage();
    }

    private void showError(ApiResponse response) {
        try {
            ErrorResponse errorResponse = gson.fromJson(response.getBody(), ErrorResponse.class);

            if (errorResponse != null) {
                messageLabel.setText(errorResponse.toDisplayText());
            } else {
                messageLabel.setText("Registration failed");
            }

        } catch (Exception e) {
            messageLabel.setText("Registration failed");
        }
    }
}