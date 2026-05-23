package com.secureinventory.controller;

import com.secureinventory.model.User;
import com.secureinventory.service.SessionService;
import com.secureinventory.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class SettingsController {
    @FXML private Label usernameLabel;
    @FXML private Label fullNameLabel;
    @FXML private Label roleLabel;

    @FXML
    private void initialize() {
        User user = SessionService.getCurrentUser();
        if (user != null) {
            usernameLabel.setText("Username: " + user.getUsername());
            fullNameLabel.setText("Full Name: " + user.getFullName());
            roleLabel.setText("Role: " + user.getRole());
        }
    }

    @FXML
    private void backToDashboard() {
        SceneManager.switchScene("/fxml/dashboard.fxml", "Secure Inventory - Dashboard");
    }
}
