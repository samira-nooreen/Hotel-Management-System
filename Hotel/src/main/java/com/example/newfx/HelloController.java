package com.example.newfx;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if ("admin".equals(username) && "admin123".equals(password)) {
            try {
                Parent dashboard = FXMLLoader.load(getClass().getResource("/com/example/newfx/dashboard.fxml"));
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(new Scene(dashboard));
                stage.setTitle("Dashboard");
            } catch (Exception e) {
                e.printStackTrace();
                errorLabel.setText("Unable to load dashboard: " + e.getMessage());
            }
        } else {
            errorLabel.setText("Invalid credentials. Try admin/admin123.");
        }
    }
}