package com.example.newfx;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class ReportsController {

    // Guest History
    @FXML private TableView<GuestHistory> guestHistoryTable;
    @FXML private TableColumn<GuestHistory, String> guestNameCol;
    @FXML private TableColumn<GuestHistory, String> roomTypeCol;
    @FXML private TableColumn<GuestHistory, String> paymentCol;
    @FXML private TableColumn<GuestHistory, String> dateCol;

    // Billing
    @FXML private TableView<Billing> billingTable;
    @FXML private TableColumn<Billing, String> billingGuestCol;
    @FXML private TableColumn<Billing, String> amountCol;
    @FXML private TableColumn<Billing, String> methodCol;
    @FXML private TableColumn<Billing, String> billDateCol;

    // Room Usage
    @FXML private TableView<RoomUsage> roomUsageTable;
    @FXML private TableColumn<RoomUsage, String> roomNumberCol;
    @FXML private TableColumn<RoomUsage, String> statusCol;
    @FXML private TableColumn<RoomUsage, String> occupancyDateCol;

    // Staff Logs
    @FXML private TableView<StaffLog> staffLogTable;
    @FXML private TableColumn<StaffLog, String> staffNameCol;
    @FXML private TableColumn<StaffLog, String> activityCol;
    @FXML private TableColumn<StaffLog, String> staffDateCol;

    // Revenue
    @FXML private TableView<Revenue> revenueTable;
    @FXML private TableColumn<Revenue, String> revenueDateCol;
    @FXML private TableColumn<Revenue, String> revenueAmountCol;

    // Occupancy
    @FXML private TableView<Occupancy> occupancyTable;
    @FXML private TableColumn<Occupancy, String> occupancyDateCol1;
    @FXML private TableColumn<Occupancy, String> occupancyRateCol;

    @FXML
    public void initialize() {
        guestHistoryTable.setItems(FXCollections.observableArrayList(
                new GuestHistory("John Doe", "Deluxe", "4500", "2025-06-25"),
                new GuestHistory("Priya Shah", "Suite", "7000", "2025-06-26"),
                new GuestHistory("Rahul Mehta", "Standard", "3200", "2025-06-20"),
                new GuestHistory("Nina Gupta", "Deluxe", "4500", "2025-06-19"),
                new GuestHistory("Amit Sharma", "Standard", "3100", "2025-06-18"),
                new GuestHistory("Meera Joshi", "Suite", "7200", "2025-06-17"),
                new GuestHistory("Karan Verma", "Deluxe", "4600", "2025-06-16"),
                new GuestHistory("Simran Kaur", "Suite", "7100", "2025-06-15"),
                new GuestHistory("Vikram Desai", "Standard", "3300", "2025-06-14"),
                new GuestHistory("Anjali Rao", "Deluxe", "4700", "2025-06-13")
        ));
        guestNameCol.setCellValueFactory(data -> data.getValue().nameProperty());
        roomTypeCol.setCellValueFactory(data -> data.getValue().roomTypeProperty());
        paymentCol.setCellValueFactory(data -> data.getValue().paymentProperty());
        dateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        billingTable.setItems(FXCollections.observableArrayList(
                new Billing("John Doe", "4500", "Card", "2025-06-25"),
                new Billing("Priya Shah", "7000", "UPI", "2025-06-26"),
                new Billing("Rahul Mehta", "3200", "Cash", "2025-06-20"),
                new Billing("Nina Gupta", "4500", "Card", "2025-06-19"),
                new Billing("Amit Sharma", "3100", "UPI", "2025-06-18"),
                new Billing("Meera Joshi", "7200", "NetBanking", "2025-06-17"),
                new Billing("Karan Verma", "4600", "Card", "2025-06-16"),
                new Billing("Simran Kaur", "7100", "Cash", "2025-06-15"),
                new Billing("Vikram Desai", "3300", "UPI", "2025-06-14"),
                new Billing("Anjali Rao", "4700", "Card", "2025-06-13")
        ));
        billingGuestCol.setCellValueFactory(data -> data.getValue().guestNameProperty());
        amountCol.setCellValueFactory(data -> data.getValue().amountProperty());
        methodCol.setCellValueFactory(data -> data.getValue().methodProperty());
        billDateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        roomUsageTable.setItems(FXCollections.observableArrayList(
                new RoomUsage("101", "Occupied", "2025-06-25"),
                new RoomUsage("102", "Available", "2025-06-26"),
                new RoomUsage("103", "Maintenance", "2025-06-20"),
                new RoomUsage("104", "Occupied", "2025-06-19"),
                new RoomUsage("105", "Available", "2025-06-18"),
                new RoomUsage("106", "Occupied", "2025-06-17"),
                new RoomUsage("107", "Occupied", "2025-06-16"),
                new RoomUsage("108", "Available", "2025-06-15"),
                new RoomUsage("109", "Maintenance", "2025-06-14"),
                new RoomUsage("110", "Occupied", "2025-06-13")
        ));
        roomNumberCol.setCellValueFactory(data -> data.getValue().roomNoProperty());
        statusCol.setCellValueFactory(data -> data.getValue().statusProperty());
        occupancyDateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        staffLogTable.setItems(FXCollections.observableArrayList(
                new StaffLog("Seema", "Checked in shift", "2025-06-25"),
                new StaffLog("Amit", "Updated booking record", "2025-06-26"),
                new StaffLog("Ravi", "Performed maintenance", "2025-06-20"),
                new StaffLog("Sunita", "Handled checkout", "2025-06-19"),
                new StaffLog("Deepak", "Cleaned rooms", "2025-06-18"),
                new StaffLog("Anu", "Front desk duty", "2025-06-17"),
                new StaffLog("Manoj", "Inventory checked", "2025-06-16"),
                new StaffLog("Pooja", "Guest support", "2025-06-15"),
                new StaffLog("Ramesh", "Night shift", "2025-06-14"),
                new StaffLog("Meena", "Reservation update", "2025-06-13")
        ));
        staffNameCol.setCellValueFactory(data -> data.getValue().nameProperty());
        activityCol.setCellValueFactory(data -> data.getValue().activityProperty());
        staffDateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        revenueTable.setItems(FXCollections.observableArrayList(
                new Revenue("2025-06-25", "9000"),
                new Revenue("2025-06-24", "8800"),
                new Revenue("2025-06-23", "7500"),
                new Revenue("2025-06-22", "9400"),
                new Revenue("2025-06-21", "8700"),
                new Revenue("2025-06-20", "7200"),
                new Revenue("2025-06-19", "6900"),
                new Revenue("2025-06-18", "8100"),
                new Revenue("2025-06-17", "9200"),
                new Revenue("2025-06-16", "9800")
        ));
        revenueDateCol.setCellValueFactory(data -> data.getValue().dateProperty());
        revenueAmountCol.setCellValueFactory(data -> data.getValue().amountProperty());

        occupancyTable.setItems(FXCollections.observableArrayList(
                new Occupancy("2025-06-25", "75%"),
                new Occupancy("2025-06-24", "72%"),
                new Occupancy("2025-06-23", "68%"),
                new Occupancy("2025-06-22", "80%"),
                new Occupancy("2025-06-21", "73%"),
                new Occupancy("2025-06-20", "65%"),
                new Occupancy("2025-06-19", "78%"),
                new Occupancy("2025-06-18", "82%"),
                new Occupancy("2025-06-17", "70%"),
                new Occupancy("2025-06-16", "76%")
        ));
        occupancyDateCol1.setCellValueFactory(data -> data.getValue().dateProperty());
        occupancyRateCol.setCellValueFactory(data -> data.getValue().rateProperty());
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) guestHistoryTable.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            showAlert("Failed to return to Dashboard.");
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Reports");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // Inner Data Classes
    public static class GuestHistory {
        private final SimpleStringProperty name, roomType, payment, date;
        public GuestHistory(String name, String roomType, String payment, String date) {
            this.name = new SimpleStringProperty(name);
            this.roomType = new SimpleStringProperty(roomType);
            this.payment = new SimpleStringProperty(payment);
            this.date = new SimpleStringProperty(date);
        }
        public SimpleStringProperty nameProperty() { return name; }
        public SimpleStringProperty roomTypeProperty() { return roomType; }
        public SimpleStringProperty paymentProperty() { return payment; }
        public SimpleStringProperty dateProperty() { return date; }
    }

    public static class Billing {
        private final SimpleStringProperty guestName, amount, method, date;
        public Billing(String guestName, String amount, String method, String date) {
            this.guestName = new SimpleStringProperty(guestName);
            this.amount = new SimpleStringProperty(amount);
            this.method = new SimpleStringProperty(method);
            this.date = new SimpleStringProperty(date);
        }
        public SimpleStringProperty guestNameProperty() { return guestName; }
        public SimpleStringProperty amountProperty() { return amount; }
        public SimpleStringProperty methodProperty() { return method; }
        public SimpleStringProperty dateProperty() { return date; }
    }

    public static class RoomUsage {
        private final SimpleStringProperty roomNo, status, date;
        public RoomUsage(String roomNo, String status, String date) {
            this.roomNo = new SimpleStringProperty(roomNo);
            this.status = new SimpleStringProperty(status);
            this.date = new SimpleStringProperty(date);
        }
        public SimpleStringProperty roomNoProperty() { return roomNo; }
        public SimpleStringProperty statusProperty() { return status; }
        public SimpleStringProperty dateProperty() { return date; }
    }

    public static class StaffLog {
        private final SimpleStringProperty name, activity, date;
        public StaffLog(String name, String activity, String date) {
            this.name = new SimpleStringProperty(name);
            this.activity = new SimpleStringProperty(activity);
            this.date = new SimpleStringProperty(date);
        }
        public SimpleStringProperty nameProperty() { return name; }
        public SimpleStringProperty activityProperty() { return activity; }
        public SimpleStringProperty dateProperty() { return date; }
    }

    public static class Revenue {
        private final SimpleStringProperty date, amount;
        public Revenue(String date, String amount) {
            this.date = new SimpleStringProperty(date);
            this.amount = new SimpleStringProperty(amount);
        }
        public SimpleStringProperty dateProperty() { return date; }
        public SimpleStringProperty amountProperty() { return amount; }
    }

    public static class Occupancy {
        private final SimpleStringProperty date, rate;
        public Occupancy(String date, String rate) {
            this.date = new SimpleStringProperty(date);
            this.rate = new SimpleStringProperty(rate);
        }
        public SimpleStringProperty dateProperty() { return date; }
        public SimpleStringProperty rateProperty() { return rate; }
    }
}
