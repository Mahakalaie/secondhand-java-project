package com.example.secondhandfx;

import com.example.secondhandfx.scenemanager.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) {
        SceneManager.setStage(stage);
        SceneManager.showLoginPage();
    }

    public static void main(String[] args) {
        launch();
    }
}