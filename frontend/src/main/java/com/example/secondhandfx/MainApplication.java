package com.example.secondhandfx;

import com.example.secondhandfx.api.ApiClient;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApplication extends Application {

    private Label resultLabel;
    private ApiClient apiClient;

    @Override
    public void start(Stage stage) {
        apiClient = new ApiClient();

        Label titleLabel = new Label("Secondhand Project");
        resultLabel = new Label("Click the button to test backend.");

        Button testButton = new Button("Test Backend");

        testButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                testBackend();
            }
        });

        VBox root = new VBox(10);
        root.getChildren().add(titleLabel);
        root.getChildren().add(testButton);
        root.getChildren().add(resultLabel);

        Scene scene = new Scene(root, 400, 250);
                scene.getStylesheets().add(getClass().getResource("/style/style.css").toExternalForm()); 

        stage.setTitle("Secondhand Frontend");
        stage.setScene(scene);
        stage.show();
    }

    private void testBackend() {
        resultLabel.setText("Sending request...");

        try {
            String response = apiClient.get("/api/health");
            resultLabel.setText(response);

        } catch (Exception e) {
            resultLabel.setText("Backend is not available.");
        }
    }

    public static void main(String[] args) {
        launch();
    }
}