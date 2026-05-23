package com.secureinventory;

import com.secureinventory.config.DatabaseConfig;
import com.secureinventory.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        SceneManager.initialize(primaryStage);
        SceneManager.switchScene("/fxml/login.fxml", "Secure Inventory - Login");
    }

    @Override
    public void stop() {
        DatabaseConfig.closeDataSource();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
