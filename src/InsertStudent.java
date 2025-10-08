import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertStudent {

    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/apple?useSSL=false&serverTimezone=UTC"; // Change to your DB URL
        String username = "root"; // Change to your DB username
        String password = ""; // Change to your DB password

        // SQL query to insert a new student record
        String sql = "INSERT INTO students (rollno, name, date_of_joining, branch_name, gender, address, phno, batch) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        // Database connection and PreparedStatement
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Setting the parameters for the PreparedStatement
            stmt.setString(1, "Y22CS3232");  // rollno (example: "S101")
            stmt.setString(2, "John Doe"); // name
            stmt.setDate(3, java.sql.Date.valueOf("2025-04-29")); // date_of_joining
            stmt.setString(4, "CSE");    // branch_name (choose from CSE, CS, AIML, DS)
            stmt.setString(5, "Male");   // gender (choose from Male, Female, Other)
            stmt.setString(6, "123 Main St, City, Country"); // address
            stmt.setString(7, "9063910778"); // phno
            stmt.setString(8, "2022-2026"); // batch

            // Execute the PreparedStatement to insert the record
            int rowsAffected = stmt.executeUpdate();

            // Print the number of rows affected
            System.out.println(rowsAffected + " row(s) inserted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

