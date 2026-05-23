package com.secureinventory.controller;

import com.secureinventory.service.AuthService;
import com.secureinventory.util.AlertUtil;
import com.secureinventory.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {
        try {
            boolean authenticated = authService.login(usernameField.getText(), passwordField.getText());

            if (authenticated) {
                SceneManager.switchScene("/fxml/dashboard.fxml", "Secure Inventory - Dashboard");
            } else {
                AlertUtil.warning("Invalid username or password.");
            }
        } catch (SQLException | IllegalStateException e) {
            AlertUtil.error("Login failed: " + e.getMessage());
        }
    }
}
