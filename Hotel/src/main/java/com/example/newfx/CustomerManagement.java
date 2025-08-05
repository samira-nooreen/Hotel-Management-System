package com.example.newfx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class CustomerManagement {

    @FXML
    private ListView<String> customerList;

    @FXML
    private TextField nameField;

    @FXML
    private TextField contactField;

    @FXML
    private TextField preferencesField;

    private ObservableList<String> customers;

    @FXML
    public void initialize() {
        // Sample customer data
        customers = FXCollections.observableArrayList(
                "Name: Riya Sharma | Contact: 9876543210 | Preferences: Pool View",
                "Name: Aryan Mehta | Contact: 9841234567 | Preferences: Near Lobby",
                "Name: Kavya Patel | Contact: 9123456789 | Preferences: High Floor",
                "Name: Aditya Rao | Contact: 9988776655 | Preferences: King Bed",
                "Name: Sneha Iyer | Contact: 9001234567 | Preferences: Quiet Room"
        );
        customerList.setItems(customers);
    }

    @FXML
    private void handleAdd() {
        String name = nameField.getText().trim();
        String contact = contactField.getText().trim();
        String preferences = preferencesField.getText().trim();

        if (name.isEmpty() || contact.isEmpty()) {
            showAlert("Please enter at least Name and Contact.");
            return;
        }

        String customer = String.format("Name: %s | Contact: %s | Preferences: %s", name, contact, preferences);
        customers.add(customer);
        clearFields();
    }

    @FXML
    private void handleEdit() {
        int selectedIndex = customerList.getSelectionModel().getSelectedIndex();
        if (selectedIndex == -1) {
            showAlert("Please select a customer to edit.");
            return;
        }

        String name = nameField.getText().trim();
        String contact = contactField.getText().trim();
        String preferences = preferencesField.getText().trim();

        if (name.isEmpty() || contact.isEmpty()) {
            showAlert("Please enter at least Name and Contact.");
            return;
        }

        String customer = String.format("Name: %s | Contact: %s | Preferences: %s", name, contact, preferences);
        customers.set(selectedIndex, customer);
        clearFields();
    }

    @FXML
    private void handleDelete() {
        int selectedIndex = customerList.getSelectionModel().getSelectedIndex();
        if (selectedIndex != -1) {
            customers.remove(selectedIndex);
            clearFields();
        } else {
            showAlert("Please select a customer to delete.");
        }
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/newfx/dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) customerList.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error loading dashboard.");
        }
    }

    private void clearFields() {
        nameField.clear();
        contactField.clear();
        preferencesField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Customer Management");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
