package QuizPage;

import LoginPage.SessionData;
import dao.Dao;
import Model.Question;
import ResultPage.ResultScreenController;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class QuizpageController implements Initializable {

    @FXML private Label userLabel;
    @FXML private Label topicLabel;
    @FXML private Label questionLabel;

    @FXML private RadioButton optionA;
    @FXML private RadioButton optionB;
    @FXML private RadioButton optionC;
    @FXML private RadioButton optionD;

    @FXML private Button nextButton;
    @FXML private Button backButton;

    private ToggleGroup optionsGroup;

    private List<Question> questions;
    private List<String> userAnswers = new ArrayList<>();

    private int currentQuestionIndex = 0;
    private String selectedTopic;

    private final Dao dao = new Dao();

    
   @Override
public void initialize(URL url, ResourceBundle rb) {

    String name = SessionData.getCurrentUsername();

    if (userLabel != null) {
        if ("Guest".equalsIgnoreCase(name)) {
            userLabel.setText("Playing as Guest");
        } else {
            userLabel.setText("User: " + name);
        }
    }

    optionsGroup = new ToggleGroup();

    if (optionA != null) optionA.setToggleGroup(optionsGroup);
    if (optionB != null) optionB.setToggleGroup(optionsGroup);
    if (optionC != null) optionC.setToggleGroup(optionsGroup);
    if (optionD != null) optionD.setToggleGroup(optionsGroup);
}


    public void setSelectedTopic(String selectedTopic) {

        this.selectedTopic = selectedTopic;

        topicLabel.setText("Topic: " + selectedTopic);

        loadQuestions();
    }

    public void loadQuestions() {

        questions = dao.getQuestionsByTopic(selectedTopic);

        if (questions == null || questions.isEmpty()) {
            showStyledAlert("No questions found for the selected topic.");
            return;
        }

        userAnswers.clear();

        for (int i = 0; i < questions.size(); i++) {
            userAnswers.add(null);
        }

        currentQuestionIndex = 0;

        showQuestion();
    }

    private void showQuestion() {

        if (questions == null || questions.isEmpty()) {
            return;
        }

        Question q = questions.get(currentQuestionIndex);

        questionLabel.setText((currentQuestionIndex + 1) + ". " + q.getQuestion());

        optionA.setText(q.getOptionA());
        optionB.setText(q.getOptionB());
        optionC.setText(q.getOptionC());
        optionD.setText(q.getOptionD());

        optionsGroup.selectToggle(null);

        
        String previousAnswer = userAnswers.get(currentQuestionIndex);

        if (previousAnswer != null) {
            for (Toggle toggle : optionsGroup.getToggles()) {

                RadioButton rb = (RadioButton) toggle;

                if (rb.getText().equals(previousAnswer)) {
                    optionsGroup.selectToggle(rb);
                    break;
                }
            }
        }

        nextButton.setText(
                currentQuestionIndex == questions.size() - 1 ? "Submit" : "Next"
        );

        backButton.setDisable(currentQuestionIndex == 0);
    }

    @FXML
    private void handleNextQuestion(ActionEvent event) {

        Toggle selectedToggle = optionsGroup.getSelectedToggle();

        if (selectedToggle == null) {
            showStyledAlert("Please select an option before proceeding.");
            return;
        }

        RadioButton selected = (RadioButton) selectedToggle;

        userAnswers.set(currentQuestionIndex, selected.getText());

        if (currentQuestionIndex == questions.size() - 1) {

            showResultPage(event);

        } else {

            currentQuestionIndex++;

            showQuestion();
        }
    }

    @FXML
    private void handleBackQuestion(ActionEvent event) {

        if (currentQuestionIndex > 0) {

            currentQuestionIndex--;

            showQuestion();
        }
    }

    private void showResultPage(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ResultPage/ResultScreen.fxml")
            );

            Parent root = loader.load();

            ResultScreenController controller = loader.getController();

            controller.setResults(questions, userAnswers);

            Stage stage = (Stage) nextButton.getScene().getWindow();

            stage.setScene(new Scene(root));

            stage.setTitle("Quiz Result");

            stage.show();

        } catch (Exception e) {

            e.printStackTrace();

            showStyledAlert("An error occurred while loading the result screen.");
        }
    }

    private void showStyledAlert(String message) {

        Dialog<Void> dialog = new Dialog<>();

        dialog.setTitle("Alert");

        dialog.getDialogPane().setStyle(
                "-fx-background-color: #1e1e2f;" +
                "-fx-border-color: #00e5ff;" +
                "-fx-border-width: 2px;" +
                "-fx-background-radius: 15;"
        );

        Label label = new Label(message);

        label.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 16px;" +
                "-fx-padding: 10px;"
        );

        dialog.getDialogPane().setContent(label);

        ButtonType okButton = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);

        dialog.getDialogPane().getButtonTypes().add(okButton);

        Button okBtn = (Button) dialog.getDialogPane().lookupButton(okButton);

        okBtn.setStyle(
                "-fx-background-color: #00e5ff;" +
                "-fx-text-fill: black;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 5 20;"
        );

        dialog.showAndWait();
    }
}