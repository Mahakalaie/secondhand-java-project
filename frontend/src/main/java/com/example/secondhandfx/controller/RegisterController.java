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

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private TextField emailField;

    @FXML
    private Label messageLabel;

    private final ApiClient apiClient = new ApiClient();
    private final Gson gson = new Gson();

    @FXML
    private void handleRegister() {
        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String phoneNumber = phoneNumberField.getText().trim();
        String email = emailField.getText().trim();

        if (fullName.isBlank() || username.isBlank() || password.isBlank() || phoneNumber.isBlank()) {
            messageLabel.setText("Full name, username, password and phone number are required");
            return;
        }

        if (password.length() < 8) {
            messageLabel.setText("Password must be at least 8 characters");
            return;
        }

        if (phoneNumber.length() != 11) {
            messageLabel.setText("Phone number must have 11 digits");
            return;
        }

        if (!phoneNumber.startsWith("09")) {
            messageLabel.setText("Phone number must start with 09");
            return;
        }

        for (int i = 0; i < phoneNumber.length(); i++) {
            char ch = phoneNumber.charAt(i);

            if (!Character.isDigit(ch)) {
                messageLabel.setText("Phone number must contain only digits");
                return;
            }
        }

        try {
            Map<String, Object> request = new HashMap<>();
            request.put("fullName", fullName);
            request.put("username", username);
            request.put("password", password);
            request.put("phoneNumber", phoneNumber);

            if (!email.isBlank()) {
                request.put("email", email);
            }

            String jsonBody = gson.toJson(request);

            ApiResponse response = apiClient.post("/api/auth/register", jsonBody);

            if (response.isSuccess()) {
                String responseBody = response.getBody();
                if (responseBody != null && responseBody.contains("registration completed successfully")) {
                    messageLabel.setText("Registration successful. Go back to login.");
                } else {
                    messageLabel.setText("Registration response: " + responseBody);
                }
            } else {
                ErrorResponse errorResponse = gson.fromJson(response.getBody(), ErrorResponse.class);
                if (errorResponse != null) {
                    messageLabel.setText(errorResponse.toDisplayText());
                } else {
                    messageLabel.setText("Registration failed");
                }
            }

        } catch (Exception e) {
            messageLabel.setText("Backend is not available or registration failed");
        }
    }

    @FXML
    private void handleBackToLogin() {
        SceneManager.showLoginPage();
    }
}