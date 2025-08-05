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

public class RoomManagementController {

    @FXML private TableView<Room> roomTable;
    @FXML private TableColumn<Room, String> roomNoCol;
    @FXML private TableColumn<Room, String> typeCol;
    @FXML private TableColumn<Room, String> priceCol;
    @FXML private TableColumn<Room, String> statusCol;

    @FXML private TextField roomNoField;
    @FXML private TextField typeField;
    @FXML private TextField priceField;
    @FXML private ComboBox<String> statusBox;

    private ObservableList<Room> roomList;

    @FXML
    public void initialize() {
        roomList = FXCollections.observableArrayList(
                new Room("101", "Single", "1500", "Available"),
                new Room("102", "Double", "2500", "Occupied"),
                new Room("103", "Deluxe", "4000", "Maintenance")
        );

        roomNoCol.setCellValueFactory(data -> data.getValue().roomNoProperty());
        typeCol.setCellValueFactory(data -> data.getValue().typeProperty());
        priceCol.setCellValueFactory(data -> data.getValue().priceProperty());
        statusCol.setCellValueFactory(data -> data.getValue().statusProperty());

        roomTable.setItems(roomList);

        statusBox.setItems(FXCollections.observableArrayList("Available", "Occupied", "Maintenance"));
    }

    @FXML
    private void handleAdd() {
        String no = roomNoField.getText();
        String type = typeField.getText();
        String price = priceField.getText();
        String status = statusBox.getValue();

        if (no.isEmpty() || type.isEmpty() || price.isEmpty() || status == null) {
            showAlert("All fields are required.");
            return;
        }

        roomList.add(new Room(no, type, price, status));
        clearFields();
    }

    @FXML
    private void handleEdit() {
        Room selected = roomTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Please select a room to edit.");
            return;
        }

        selected.setRoomNo(roomNoField.getText());
        selected.setType(typeField.getText());
        selected.setPrice(priceField.getText());
        selected.setStatus(statusBox.getValue());
        roomTable.refresh();
        clearFields();
    }

    @FXML
    private void handleDelete() {
        Room selected = roomTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            roomList.remove(selected);
            clearFields();
        } else {
            showAlert("Please select a room to delete.");
        }
    }

    @FXML
    private void handleBackToDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) roomTable.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Failed to load Dashboard.");
        }
    }

    private void clearFields() {
        roomNoField.clear();
        typeField.clear();
        priceField.clear();
        statusBox.setValue(null);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Room Management");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static class Room {
        private final SimpleStringProperty roomNo;
        private final SimpleStringProperty type;
        private final SimpleStringProperty price;
        private final SimpleStringProperty status;

        public Room(String roomNo, String type, String price, String status) {
            this.roomNo = new SimpleStringProperty(roomNo);
            this.type = new SimpleStringProperty(type);
            this.price = new SimpleStringProperty(price);
            this.status = new SimpleStringProperty(status);
        }

        public String getRoomNo() { return roomNo.get(); }
        public void setRoomNo(String val) { roomNo.set(val); }
        public SimpleStringProperty roomNoProperty() { return roomNo; }

        public String getType() { return type.get(); }
        public void setType(String val) { type.set(val); }
        public SimpleStringProperty typeProperty() { return type; }

        public String getPrice() { return price.get(); }
        public void setPrice(String val) { price.set(val); }
        public SimpleStringProperty priceProperty() { return price; }

        public String getStatus() { return status.get(); }
        public void setStatus(String val) { status.set(val); }
        public SimpleStringProperty statusProperty() { return status; }
    }
}
