package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import utils.UserStore;
import models.User;

public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label messageLabel;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        User user = UserStore.getUser(username);
        if (user != null && user.getPassword().equals(password)) {
            messageLabel.setText("✅ Login successful!");

            // 🧹 Clear input fields after success
            usernameField.clear();
            passwordField.clear();
        } else {
            messageLabel.setText("❌ Invalid credentials.");
        }
    }

    @FXML
    private void goToSignUp() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/signup.fxml"));
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
