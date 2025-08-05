package com.example.newfx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class DashboardController {

    @FXML
    private Button logoutButton;

    private void switchScene(String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/newfx/" + fxmlFile));
            Parent view = loader.load();
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(new Scene(view));
            stage.setTitle(title);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML private void handleBooking() {
        switchScene("booking.fxml", "Booking Management");
    }

    @FXML private void handleCustomer() {
        switchScene("customer.fxml", "Customer Management");
    }

    @FXML private void handleRoom() {
        switchScene("rooms.fxml", "Room Management");
    }

    @FXML private void handleBilling() {
        switchScene("billing.fxml", "Billing & Payment");
    }

    @FXML private void handleStaff() {
        switchScene("staff.fxml", "Staff Management");
    }

    @FXML private void handleReports() {
        switchScene("reports.fxml", "Reports & History");
    }

    @FXML private void handleLogout() {
        switchScene("hello-view.fxml", "Login");
    }
}
