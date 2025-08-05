package com.example.newfx;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.time.LocalDate;

public class BookingController {

    @FXML
    private Button backButton;

    @FXML
    private TextField customerField;

    @FXML
    private ComboBox<String> roomCombo;

    @FXML
    private DatePicker checkInDate;

    @FXML
    private DatePicker checkOutDate;

    @FXML
    private Spinner<Integer> guestSpinner;

    @FXML
    private TextArea specialRequests;

    @FXML
    private ImageView backgroundImageView; // Added fx:id

    @FXML
    private void initialize() {
        // Set items for roomCombo
        roomCombo.setItems(FXCollections.observableArrayList(
                "1 - Single (₹1500/night)",
                "2 - Double (₹2500/night)",
                "3 - Twin (₹2600/night)",
                "4 - Triple (₹3200/night)",
                "5 - Quad (₹3800/night)",
                "6 - Deluxe (₹4200/night)",
                "7 - Superior (₹4600/night)",
                "8 - Executive (₹5000/night)",
                "9 - Junior Suite (₹6000/night)",
                "10 - Executive Suite (₹7500/night)",
                "11 - Presidential Suite (₹12000/night)",
                "12 - Penthouse Suite (₹15000/night)",
                "13 - Family Room (₹5500/night)",
                "14 - Connecting Rooms (₹6800/night)",
                "15 - Accessible Room (₹3000/night)"
        ));

        // Set Spinner range
        guestSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 5, 1));

        // Apply Gaussian blur to background image
        if (backgroundImageView != null) {
            GaussianBlur blur = new GaussianBlur(10); // Adjust radius as needed
            backgroundImageView.setEffect(blur);
        }
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/newfx/dashboard.fxml"));
            Parent dashboardView = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(dashboardView));
            stage.setTitle("Dashboard");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleConfirmBooking() {
        String customer = customerField.getText();
        String room = roomCombo.getValue();
        LocalDate checkIn = checkInDate.getValue();
        LocalDate checkOut = checkOutDate.getValue();
        int guests = guestSpinner.getValue();
        String requests = specialRequests.getText();

        if (customer == null || customer.trim().isEmpty() ||
                room == null || checkIn == null || checkOut == null || checkOut.isBefore(checkIn)) {
            showAlert("Invalid booking details.");
            return;
        }

        System.out.println("Booking confirmed for " + customer + " in room " + room);
        showAlert("Booking confirmed successfully.");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
