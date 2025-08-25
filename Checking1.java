package jdbctesting;
import java.sql.*;

public class Checking1 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testing1";
        String user = "root";
        String password = "Encora@12345";

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected!");

            // Create a table
            String createTable = "CREATE TABLE IF NOT EXISTS Employee ("
                               + "id INT PRIMARY KEY AUTO_INCREMENT, "
                               + "name VARCHAR(50), "
                               + "salary INT)";
            
            Statement stmt = con.createStatement();
            stmt.executeUpdate(createTable);
            System.out.println("Table created successfully!");

            // Close connection
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
