package ResultPage;

import LoginPage.SessionData;
import Model.Question;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;

import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;

import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.util.List;

public class ResultScreenController {

    @FXML private Label resultUserLabel;
    @FXML private Label scoreLabel;
    @FXML private Label feedbackLabel;

    @FXML private VBox resultsBox;
    @FXML private ScrollPane scrollPane;

    @FXML private Button homeButton;
    @FXML private Button exitButton;

    private int score = 0;

    
    @FXML
    public void initialize() {

        String name = SessionData.getCurrentUsername();

        if ("Guest".equalsIgnoreCase(name)) {
            resultUserLabel.setText("");
        } else {
            resultUserLabel.setText("Congratulations, " + name + "!");
        }
    }

    
    public void setResults(List<Question> questions, List<String> userAnswers) {

        resultsBox.getChildren().clear();
        score = 0;

        for (int i = 0; i < questions.size(); i++) {

            Question q = questions.get(i);

            String userAnswer = userAnswers.get(i);
            String correctAnswer = getCorrectOptionText(q);

            boolean isCorrect =
                    userAnswer != null && userAnswer.equalsIgnoreCase(correctAnswer);

            if (isCorrect) {
                score++;
            }

            Label questionLabel = new Label((i + 1) + ". " + q.getQuestion());
            questionLabel.getStyleClass().add("question-label");

            Label userAnswerLabel = new Label(
                    "Your Answer: " +
                    (userAnswer == null ? "Not Answered" : userAnswer)
            );

            if (isCorrect) {
                userAnswerLabel.setStyle("-fx-text-fill: #00ff00;");
            } else {
                userAnswerLabel.setStyle("-fx-text-fill: #ff4444;");
            }

            Label correctAnswerLabel =
                    new Label("Correct Answer: " + correctAnswer);

            VBox questionBox = new VBox(
                    5,
                    questionLabel,
                    userAnswerLabel,
                    correctAnswerLabel
            );

            questionBox.setMinWidth(Region.USE_COMPUTED_SIZE);
            questionBox.setMaxWidth(Double.MAX_VALUE);
            questionBox.setStyle("-fx-padding: 10;");

            resultsBox.getChildren().add(questionBox);
        }

        
        scoreLabel.setText("Your Score: " + score + " / " + questions.size());

        
        double percentage = (score * 100.0) / questions.size();

        
        if (percentage < 40) {

            feedbackLabel.setText(
                String.format("Score: %.1f%% - You need to study more 📚", percentage)
            );

            feedbackLabel.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 18px;");

        }
        else if (percentage < 80) {

            feedbackLabel.setText(
                String.format("Score: %.1f%% - You are doing very well 👍", percentage)
            );

            feedbackLabel.setStyle("-fx-text-fill: #ffcc00; -fx-font-size: 18px;");

        }
        else {

            feedbackLabel.setText(
                String.format("Score: %.1f%% - You are crushing it! 🔥", percentage)
            );

            feedbackLabel.setStyle("-fx-text-fill: #00ffcc; -fx-font-size: 18px;");
        }
    }


    private String getCorrectOptionText(Question q) {

        switch (q.getCorrectOption().toUpperCase()) {

            case "A":
                return q.getOptionA();

            case "B":
                return q.getOptionB();

            case "C":
                return q.getOptionC();

            case "D":
                return q.getOptionD();

            default:
                return "";
        }
    }

    @FXML
    private void handleHome(ActionEvent event) {

        try {

            Parent root =
                    FXMLLoader.load(
                            getClass().getResource("/WelcomePage/WelcomeScreen.fxml")
                    );

            Stage stage = (Stage) homeButton.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Welcome");

            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    @FXML
    private void handleExit(ActionEvent event) {

        Stage stage = (Stage) exitButton.getScene().getWindow();
        stage.close();
    }
}