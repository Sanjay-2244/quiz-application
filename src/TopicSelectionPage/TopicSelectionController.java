package TopicSelectionPage;

import LoginPage.SessionData;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.stage.Stage;

import QuizPage.QuizpageController;

import java.io.IOException;

public class TopicSelectionController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private void initialize() {

        String name = SessionData.getCurrentUsername();

        if ("Guest".equalsIgnoreCase(name)) {
            welcomeLabel.setText("Welcome!");
        } else {
            welcomeLabel.setText("Welcome, " + name + "...");
        }
    }

    @FXML
    private void handleTopicSelection(ActionEvent event) {

        Button clickedButton = (Button) event.getSource();
        String selectedTopic = clickedButton.getText();

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/QuizPage/Quizpage.fxml")
            );

            Parent root = loader.load();

            QuizpageController controller = loader.getController();

            controller.setSelectedTopic(selectedTopic);

            Stage stage = (Stage) clickedButton.getScene().getWindow();

            stage.setScene(new Scene(root));

            stage.setTitle("Quiz Page");

            stage.show();

        } catch (IOException e) {

            e.printStackTrace();

            System.out.println("Error loading Quiz page");

        }
    }
}