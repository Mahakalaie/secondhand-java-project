package com.example.secondhandfx;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class MainApplication extends Application {

    private Label resultLabel;

    @Override
    public void start(Stage stage) {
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

        stage.setTitle("Secondhand Frontend");
        stage.setScene(scene);
        stage.show();
    }

    private void testBackend() {
        resultLabel.setText("Sending request...");

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    HttpClient client = HttpClient.newHttpClient();

                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create("http://localhost:8080/api/health"))
                            .GET()
                            .build();

                    HttpResponse<String> response = client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

                    Platform.runLater(new Runnable() {
                        @Override
                        public void run() {
                            resultLabel.setText(response.body());
                        }
                    });

                } catch (Exception e) {
                    Platform.runLater(new Runnable() {
                        @Override
                        public void run() {
                            resultLabel.setText("Backend is not available.");
                        }
                    });
                }
            }
        });

        thread.start();
    }

    public static void main(String[] args) {
        launch();
    }
}