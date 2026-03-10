package dao;

import Model.Question;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Dao {

    private static final String URL = "jdbc:postgresql://localhost:5432/QuizApp";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Lazyboy2244";

    private Connection connect() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<Question> getQuestionsByTopic(String topic) {

        List<Question> questions = new ArrayList<>();

        String query =
                "SELECT question, option_a, option_b, option_c, option_d, correct_option " +
                "FROM questions " +
                "WHERE topic = ? " +
                "ORDER BY RANDOM() " +
                "LIMIT 25";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, topic);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Question q = new Question(
                        rs.getString("question"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_option")
                );

                questions.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return questions;
    }
}