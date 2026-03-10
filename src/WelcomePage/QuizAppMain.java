package WelcomePage;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class QuizAppMain extends Application {
    static Stage main = new Stage();
    @Override
    public void start(Stage dummy) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("WelcomeScreen.fxml"));
        
        Scene scene = new Scene(root);
        main.setScene(scene);
        main.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
