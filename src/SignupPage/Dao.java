package SignupPage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Dao {

    
    public static String validateUser(String username, String password) {

        String sql = "SELECT full_name FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DatabaseSignUp.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("full_name"); 
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; 
    }

    
    public static boolean userExists(String username) {

        String sql = "SELECT username FROM users WHERE username = ?";

        try (Connection conn = DatabaseSignUp.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            return rs.next(); 

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

   
    public static boolean registerUser(String fullName, String dob, String username, String password) {

      
        if (userExists(username)) {
            System.out.println("Username already exists!");
            return false;
        }

        String sql = "INSERT INTO users (full_name, date_of_birth, username, password) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseSignUp.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, fullName);

            stmt.setDate(2, java.sql.Date.valueOf(dob));

            stmt.setString(3, username);

            stmt.setString(4, password);

            int rowsInserted = stmt.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.err.println("Database Error: " + e.getMessage());

            return false;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}