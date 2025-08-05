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

public class StaffController {

    @FXML private TableView<Staff> staffTable;
    @FXML private TableColumn<Staff, String> idCol;
    @FXML private TableColumn<Staff, String> nameCol;
    @FXML private TableColumn<Staff, String> roleCol;
    @FXML private TableColumn<Staff, String> contactCol;
    @FXML private TableColumn<Staff, String> statusCol;

    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField roleField;
    @FXML private TextField contactField;
    @FXML private ComboBox<String> statusBox;

    private ObservableList<Staff> staffList;

    @FXML
    public void initialize() {
        staffList = FXCollections.observableArrayList(
                new Staff("1", "Amit", "Receptionist", "9876543210", "Active"),
                new Staff("2", "Seema", "Manager", "9123456780", "Active"),
                new Staff("3", "Rahul", "Housekeeping", "7894561230", "Active"),
                new Staff("4", "Sneha", "Chef", "9081726354", "Inactive"),
                new Staff("5", "Raj", "Security", "9988776655", "Active"),
                new Staff("6", "Pooja", "Waitress", "7865342198", "Active"),
                new Staff("7", "Manish", "Receptionist", "9123984712", "Inactive"),
                new Staff("8", "Divya", "Manager", "9812374650", "Active"),
                new Staff("9", "Vikram", "Housekeeping", "9898989898", "Active"),
                new Staff("10", "Kavita", "Chef", "8234567890", "Active"),
                new Staff("11", "Rohit", "Security", "7890123456", "Active"),
                new Staff("12", "Neha", "Waitress", "8076543210", "Inactive"),
                new Staff("13", "Arjun", "Receptionist", "9012345678", "Active"),
                new Staff("14", "Ritu", "Manager", "8823456789", "Active"),
                new Staff("15", "Karan", "Housekeeping", "7766554433", "Active"),
                new Staff("16", "Isha", "Chef", "9090909090", "Inactive"),
                new Staff("17", "Tarun", "Security", "8000000001", "Active"),
                new Staff("18", "Anjali", "Waitress", "8000000002", "Active"),
                new Staff("19", "Sandeep", "Receptionist", "8000000003", "Inactive"),
                new Staff("20", "Meena", "Manager", "8000000004", "Active"),
                new Staff("21", "Deepak", "Housekeeping", "8000000005", "Active"),
                new Staff("22", "Rina", "Chef", "8000000006", "Active"),
                new Staff("23", "Harsh", "Security", "8000000007", "Inactive"),
                new Staff("24", "Sakshi", "Waitress", "8000000008", "Active"),
                new Staff("25", "Yash", "Receptionist", "8000000009", "Active"),
                new Staff("26", "Priya", "Manager", "8000000010", "Active"),
                new Staff("27", "Gaurav", "Housekeeping", "8000000011", "Active"),
                new Staff("28", "Nisha", "Chef", "8000000012", "Inactive"),
                new Staff("29", "Ankit", "Security", "8000000013", "Active"),
                new Staff("30", "Komal", "Waitress", "8000000014", "Active")
        );

        idCol.setCellValueFactory(data -> data.getValue().idProperty());
        nameCol.setCellValueFactory(data -> data.getValue().nameProperty());
        roleCol.setCellValueFactory(data -> data.getValue().roleProperty());
        contactCol.setCellValueFactory(data -> data.getValue().contactProperty());
        statusCol.setCellValueFactory(data -> data.getValue().statusProperty());

        staffTable.setItems(staffList);

        statusBox.setItems(FXCollections.observableArrayList("Active", "Inactive"));
    }

    @FXML
    private void handleAdd() {
        String id = idField.getText();
        String name = nameField.getText();
        String role = roleField.getText();
        String contact = contactField.getText();
        String status = statusBox.getValue();

        if (id.isEmpty() || name.isEmpty() || role.isEmpty() || contact.isEmpty() || status == null) {
            showAlert("Please fill in all fields.");
            return;
        }

        staffList.add(new Staff(id, name, role, contact, status));
        clearFields();
    }

    @FXML
    private void handleEdit() {
        Staff selected = staffTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Please select a staff member to edit.");
            return;
        }

        selected.setId(idField.getText());
        selected.setName(nameField.getText());
        selected.setRole(roleField.getText());
        selected.setContact(contactField.getText());
        selected.setStatus(statusBox.getValue());
        staffTable.refresh();
        clearFields();
    }

    @FXML
    private void handleDelete() {
        Staff selected = staffTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            staffList.remove(selected);
            clearFields();
        } else {
            showAlert("Please select a staff member to delete.");
        }
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("dashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) staffTable.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Failed to return to Dashboard.");
        }
    }

    private void clearFields() {
        idField.clear();
        nameField.clear();
        roleField.clear();
        contactField.clear();
        statusBox.setValue(null);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Staff Management");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static class Staff {
        private final SimpleStringProperty id;
        private final SimpleStringProperty name;
        private final SimpleStringProperty role;
        private final SimpleStringProperty contact;
        private final SimpleStringProperty status;

        public Staff(String id, String name, String role, String contact, String status) {
            this.id = new SimpleStringProperty(id);
            this.name = new SimpleStringProperty(name);
            this.role = new SimpleStringProperty(role);
            this.contact = new SimpleStringProperty(contact);
            this.status = new SimpleStringProperty(status);
        }

        public String getId() { return id.get(); }
        public void setId(String val) { id.set(val); }
        public SimpleStringProperty idProperty() { return id; }

        public String getName() { return name.get(); }
        public void setName(String val) { name.set(val); }
        public SimpleStringProperty nameProperty() { return name; }

        public String getRole() { return role.get(); }
        public void setRole(String val) { role.set(val); }
        public SimpleStringProperty roleProperty() { return role; }

        public String getContact() { return contact.get(); }
        public void setContact(String val) { contact.set(val); }
        public SimpleStringProperty contactProperty() { return contact; }

        public String getStatus() { return status.get(); }
        public void setStatus(String val) { status.set(val); }
        public SimpleStringProperty statusProperty() { return status; }
    }
}
