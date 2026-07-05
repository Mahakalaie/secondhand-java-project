package com.example.secondhandfx.scenemanager;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
    private static Stage mainStage;

    public static void setStage(Stage stage) {
        mainStage = stage;
    }

    public static void changeScene(Parent root) {
        Scene scene = new Scene(root, 500, 350);
        mainStage.setScene(scene);
        mainStage.show();
    }

    public static void changeScene(Parent root, String title) {
        Scene scene = new Scene(root, 500, 350);
        mainStage.setTitle(title);
        mainStage.setScene(scene);
        mainStage.show();
    }
}