package user_mangement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class UserManagement {

    private static final String URL = "jdbc:mysql://localhost:3306/user_management";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static void dbUserManagement() {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("You're connected to the database successfully!");
            connection.close();
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }

    public static void insertDatatoDatabase(int id, String email, String username, String firstname, String lastname) {
        // 1. Fully defined SQL query string with placeholders ('?')
        // Including 'uuid' and a placeholder password_hash to ensure constraints pass
        String sql = "INSERT INTO users (id, uuid, email, username, password_hash, first_name, last_name) VALUES (?, ?, ?, ?, ?, ?, ?)";

        // 2. Open connection & prepare the statement using try-with-resources (auto-closes resources)
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            // Generate a random UUID string for your uuid column
            String generatedUuid = UUID.randomUUID().toString();

            // 3. Map parameters to the '?' placeholders by index (starting at 1)
            pstmt.setInt(1, id);
            pstmt.setString(2, generatedUuid);
            pstmt.setString(3, email);
            pstmt.setString(4, username);
            pstmt.setString(5, "default_hashed_password"); // placeholder password
            pstmt.setString(6, firstname);
            pstmt.setString(7, lastname);

            // 4. Execute the update query
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Data inserted into the database successfully for user: " + username);
            }

        } catch (SQLException e) {
            System.out.println("Failed to insert data into the database!");
            e.printStackTrace();
        }
    }

    //Search data in database 
    public static void searchDatadb(int id){
        String search = "SELECT * FROM users WHERE id= ?";
        try(  
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement pstmt = con.prepareStatement(search);
        ) {
          pstmt.setInt(1, id);
          ResultSet rs = pstmt.executeQuery();
          if(rs.next()){
            System.out.println(" User has found by ID");
            System.out.println("ID: "+rs.getInt("id"));
            System.out.println("Username: "+rs.getString("username"));
            System.out.println("Email"+rs.getString("email"));
          }else{
            System.out.println(" User not found, Your id is invalide");
          }

        } catch (Exception e) {
            System.out.println("Your connecting with database is false, Please try again"+e.getMessage());
        }
    }

    public static void main(String[] args) {
        dbUserManagement();
        // Running your data insertion test
        insertDatatoDatabase(1001, "samith@gmail.com", "Samith", "Mun", "Samith");
        searchDatadb(1001);
    }
}