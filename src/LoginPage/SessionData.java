package LoginPage;

public class SessionData {
    private static String currentUsername = "Guest";
    private static String fullName = "Guest";

    public static void setCurrentUsername(String username) {
        SessionData.currentUsername = username;
    }

    public static String getCurrentUsername() {
        return currentUsername;
    }

    public static void setFullName(String name) {
        SessionData.fullName = name;
    }

    public static String getFullName() {
        return fullName;
    }
}
