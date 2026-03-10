package LoginPage;


import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.event.ActionEvent;
import javafx.scene.Node;

public class LoginScreenController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
       

        if (username.isEmpty() || password.isEmpty()) {
            showAlert(AlertType.WARNING, "Username and Password are required!");
            return;
        }

        SessionData.setCurrentUsername(username);
        loadScene(event, "/TopicSelectionPage/TopicSelectionScreen.fxml");
    }

    @FXML
    private void continueAsGuest(ActionEvent event) {
        SessionData.setCurrentUsername("Guest");
        loadScene(event, "/TopicSelectionPage/TopicSelectionScreen.fxml");
    }

@FXML
private void handleSignUp(ActionEvent event) {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/SignupPage/SignupScreen.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        
        System.out.println(getClass().getResource("/SignupPage/SignupScreen.fxml"));


    } catch (Exception e) {
        e.printStackTrace();
        showAlert(AlertType.ERROR, "Could not load Sign Up screen. Make sure the FXML file exists and is correctly named.");
    }
}


    private void loadScene(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(AlertType.ERROR, "Failed to load screen: " + fxmlPath);
        }
    }

    private void showAlert(AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Login Info");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
