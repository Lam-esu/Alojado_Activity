package com.secureinventory.controller;

import com.secureinventory.dao.ProductDao;
import com.secureinventory.model.Product;
import com.secureinventory.util.AlertUtil;
import com.secureinventory.util.SceneManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;

public class RecordsController {
    @FXML private TableView<Product> productTable;
    @FXML private TableColumn<Product, Integer> idColumn;
    @FXML private TableColumn<Product, String> nameColumn;
    @FXML private TableColumn<Product, String> categoryColumn;
    @FXML private TableColumn<Product, Integer> quantityColumn;
    @FXML private TableColumn<Product, Double> priceColumn;

    @FXML private TextField nameField;
    @FXML private TextField categoryField;
    @FXML private TextField quantityField;
    @FXML private TextField priceField;

    private final ProductDao productDao = new ProductDao();

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));
        categoryColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCategory()));
        quantityColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getQuantity()).asObject());
        priceColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getPrice()).asObject());

        productTable.getSelectionModel().selectedItemProperty().addListener((obs, oldItem, selected) -> {
            if (selected != null) {
                nameField.setText(selected.getName());
                categoryField.setText(selected.getCategory());
                quantityField.setText(String.valueOf(selected.getQuantity()));
                priceField.setText(String.valueOf(selected.getPrice()));
            }
        });

        loadProducts();
    }

    @FXML
    private void createProduct() {
        try {
            Product product = getProductFromForm();
            productDao.create(product);
            clearForm();
            loadProducts();
            AlertUtil.info("Product created successfully.");
        } catch (Exception e) {
            AlertUtil.error("Create failed: " + e.getMessage());
        }
    }

    @FXML
    private void updateProduct() {
        Product selected = productTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertUtil.warning("Select a product to update.");
            return;
        }

        try {
            Product product = getProductFromForm();
            product.setId(selected.getId());
            productDao.update(product);
            clearForm();
            loadProducts();
            AlertUtil.info("Product updated successfully.");
        } catch (Exception e) {
            AlertUtil.error("Update failed: " + e.getMessage());
        }
    }

    @FXML
    private void deleteProduct() {
        Product selected = productTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertUtil.warning("Select a product to delete.");
            return;
        }

        try {
            productDao.delete(selected.getId());
            clearForm();
            loadProducts();
            AlertUtil.info("Product deleted successfully.");
        } catch (SQLException e) {
            AlertUtil.error("Delete failed: " + e.getMessage());
        }
    }

    @FXML
    private void clearForm() {
        productTable.getSelectionModel().clearSelection();
        nameField.clear();
        categoryField.clear();
        quantityField.clear();
        priceField.clear();
    }

    @FXML
    private void backToDashboard() {
        SceneManager.switchScene("/fxml/dashboard.fxml", "Secure Inventory - Dashboard");
    }

    private void loadProducts() {
        try {
            productTable.setItems(FXCollections.observableArrayList(productDao.findAll()));
        } catch (SQLException e) {
            AlertUtil.error("Failed to load products: " + e.getMessage());
        }
    }

    private Product getProductFromForm() {
        String name = nameField.getText().trim();
        String category = categoryField.getText().trim();

        if (name.isBlank() || category.isBlank()) {
            throw new IllegalArgumentException("Name and category are required.");
        }

        int quantity;
        double price;

        try {
            quantity = Integer.parseInt(quantityField.getText().trim());
            price = Double.parseDouble(priceField.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Quantity must be a whole number and price must be numeric.");
        }

        if (quantity < 0 || price < 0) {
            throw new IllegalArgumentException("Quantity and price cannot be negative.");
        }

        return new Product(0, name, category, quantity, price);
    }
}
