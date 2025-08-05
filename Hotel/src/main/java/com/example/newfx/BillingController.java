package com.example.newfx;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class BillingController {

    @FXML private TableView<Item> billTable;
    @FXML private TableColumn<Item, String> itemCol;
    @FXML private TableColumn<Item, String> amountCol;
    @FXML private TableColumn<Item, String> roomTypeCol;
    @FXML private TableColumn<Item, String> dateCol;
    @FXML private TableColumn<Item, String> nameCol;
    @FXML private TableColumn<Item, String> contactCol;

    @FXML private TextField discountField;
    @FXML private Label totalLabel;
    @FXML private ComboBox<String> paymentModeBox;

    private ObservableList<Item> billItems;
    private double totalAmount = 0;

    @FXML
    public void initialize() {
        billItems = FXCollections.observableArrayList(
                new Item("Room Charges", "3000", "Deluxe", "2025-06-27", "John Doe", "9876543210"),
                new Item("Food Service", "1200", "Deluxe", "2025-06-27", "John Doe", "9876543210"),
                new Item("Laundry", "300", "Deluxe", "2025-06-27", "John Doe", "9876543210")
        );

        itemCol.setCellValueFactory(data -> data.getValue().itemNameProperty());
        amountCol.setCellValueFactory(data -> data.getValue().amountProperty());
        roomTypeCol.setCellValueFactory(data -> data.getValue().roomTypeProperty());
        dateCol.setCellValueFactory(data -> data.getValue().dateProperty());
        nameCol.setCellValueFactory(data -> data.getValue().guestNameProperty());
        contactCol.setCellValueFactory(data -> data.getValue().guestContactProperty());

        billTable.setItems(billItems);
        paymentModeBox.setItems(FXCollections.observableArrayList("Cash", "Card", "UPI"));

        calculateTotal();
    }

    private void calculateTotal() {
        totalAmount = billItems.stream()
                .mapToDouble(item -> Double.parseDouble(item.getAmount()))
                .sum();
        totalLabel.setText("Total: ₹" + totalAmount);
    }

    @FXML
    private void applyDiscount() {
        String discountText = discountField.getText().trim();
        if (discountText.isEmpty()) {
            showAlert("Please enter a discount amount.");
            return;
        }

        try {
            double discount = Double.parseDouble(discountText);
            if (discount < 0 || discount > totalAmount) {
                showAlert("Invalid discount amount.");
                return;
            }
            totalLabel.setText("Total after Discount: ₹" + (totalAmount - discount));
        } catch (NumberFormatException e) {
            showAlert("Please enter a valid number.");
        }
    }

    @FXML
    private void payNow() {
        String method = paymentModeBox.getValue();
        if (method == null || method.isEmpty()) {
            showAlert("Please select a payment method.");
            return;
        }
        showAlert("Payment of ₹" + totalAmount + " via " + method + " was successful. Thank you!");
    }

    @FXML
    private void handleBackToDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) billTable.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            showAlert("Failed to load Dashboard.");
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Billing");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static class Item {
        private final SimpleStringProperty itemName;
        private final SimpleStringProperty amount;
        private final SimpleStringProperty roomType;
        private final SimpleStringProperty date;
        private final SimpleStringProperty guestName;
        private final SimpleStringProperty guestContact;

        public Item(String itemName, String amount, String roomType, String date, String guestName, String guestContact) {
            this.itemName = new SimpleStringProperty(itemName);
            this.amount = new SimpleStringProperty(amount);
            this.roomType = new SimpleStringProperty(roomType);
            this.date = new SimpleStringProperty(date);
            this.guestName = new SimpleStringProperty(guestName);
            this.guestContact = new SimpleStringProperty(guestContact);
        }

        public String getItemName() { return itemName.get(); }
        public String getAmount() { return amount.get(); }
        public String getRoomType() { return roomType.get(); }
        public String getDate() { return date.get(); }
        public String getGuestName() { return guestName.get(); }
        public String getGuestContact() { return guestContact.get(); }

        public SimpleStringProperty itemNameProperty() { return itemName; }
        public SimpleStringProperty amountProperty() { return amount; }
        public SimpleStringProperty roomTypeProperty() { return roomType; }
        public SimpleStringProperty dateProperty() { return date; }
        public SimpleStringProperty guestNameProperty() { return guestName; }
        public SimpleStringProperty guestContactProperty() { return guestContact; }
    }
}
