package SignupPage;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseSignUp {

    private static final String URL = "jdbc:postgresql://localhost:5432/QuizApp";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Lazyboy2244";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}


