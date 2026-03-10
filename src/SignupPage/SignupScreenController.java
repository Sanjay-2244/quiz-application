package SignupPage;

import LoginPage.SessionData;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.control.Alert.AlertType;

public class SignupScreenController {

    @FXML private TextField fullNameField;
    @FXML private DatePicker dobPicker;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    
    @FXML
    private void handleRegister(ActionEvent event) {

        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();

        String dob = "";

        if (dobPicker.getValue() != null) {
            dob = dobPicker.getValue().toString();
        }

        
        if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || dob.isEmpty()) {
            showAlert(AlertType.WARNING, "All fields are required.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showAlert(AlertType.ERROR, "Passwords do not match.");
            return;
        }

        boolean success = Dao.registerUser(fullName, dob, username, password);

        if (success) {

            
            SessionData.setFullName(fullName);
            SessionData.setCurrentUsername(username);

            showAlert(AlertType.INFORMATION, "Registration successful!");

            clearFields();

        } else {

            showAlert(AlertType.ERROR, "Registration failed. Username may already exist.");

        }
    }

   
    private void clearFields() {

        fullNameField.clear();
        dobPicker.setValue(null);
        usernameField.clear();
        passwordField.clear();
        confirmPasswordField.clear();
    }

    private void showAlert(AlertType type, String message) {

        Alert alert = new Alert(type);

        alert.setTitle("Sign Up");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    
    @FXML
    private void handleBackToLogin(ActionEvent event) {

        try {

            Parent root = FXMLLoader.load(getClass().getResource("/LoginPage/LoginScreen.fxml"));

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));

            stage.setTitle("Login");

            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}