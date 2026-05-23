package com.secureinventory.controller;

import com.secureinventory.model.User;
import com.secureinventory.service.SessionService;
import com.secureinventory.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {
    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;

    @FXML
    private void initialize() {
        User user = SessionService.getCurrentUser();
        if (user != null) {
            welcomeLabel.setText("Welcome, " + user.getFullName());
            roleLabel.setText("Role: " + user.getRole());
        }
    }

    @FXML
    private void goToRecords() {
        SceneManager.switchScene("/fxml/records.fxml", "Secure Inventory - Records");
    }

    @FXML
    private void goToSettings() {
        SceneManager.switchScene("/fxml/settings.fxml", "Secure Inventory - Settings");
    }

    @FXML
    private void logout() {
        SessionService.logout();
        SceneManager.switchScene("/fxml/login.fxml", "Secure Inventory - Login");
    }
}
