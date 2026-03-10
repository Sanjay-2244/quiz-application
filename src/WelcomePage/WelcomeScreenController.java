package WelcomePage;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class WelcomeScreenController implements Initializable {

    @FXML
    private Label welcomeText;
    
    @FXML
    private Button startButton;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }

    @FXML
    private void handleStartQuiz(ActionEvent event){
        try {
           
            Parent root = FXMLLoader.load(getClass().getResource("/LoginPage/LoginScreen.fxml"));

            
            Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
            
         
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
