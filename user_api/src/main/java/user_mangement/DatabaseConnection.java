package user_mangement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Replace 'user_management' with your actual database name
    private static final String URL = "jdbc:mysql://localhost:3306/user_management";
    private static final String USER = "root";
    private static final String PASSWORD = "1234"; 

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // 1. Load the MySQL driver (Optional in newer Java versions, but good practice)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Establish the connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to the MySQL database successfully!");
            
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Connection failed! Check your URL, username, or password.");
            e.printStackTrace();
        }
        return connection;
    }

    // Quick main method to test if your connection works
    public static void main(String[] args) {
        getConnection();
    }
}