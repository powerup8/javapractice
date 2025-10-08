import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertSubject {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/apple";
        String username = "root";
        String password = ""; // Leave empty if no password in XAMPP

        try {
        	 Class.forName("com.mysql.jdbc.Driver");

            Connection conn = DriverManager.getConnection(url, username, password);

            String sql = "INSERT INTO subjects (subjectcode, subjectname, credits, year, branch_name, academicyear, sem) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            // Sample data
            pstmt.setString(1, "332");
            pstmt.setString(2, "ATCD");
            pstmt.setInt(3, 3);
            pstmt.setInt(4, 3);
            pstmt.setString(5, "CSE");
            pstmt.setString(6, "2024-2025");
            pstmt.setInt(7, 2); // Assuming Semester 5 for Third Year

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Subject record inserted successfully!");
            }

            pstmt.close();
            conn.close();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
