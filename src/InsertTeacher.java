import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertTeacher {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/apple";
        String username = "root";
        String password = ""; // XAMPP default

        try {
        	Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, username, password);

            String sql = "INSERT INTO Teachers (teacher_id, full_name, email, username, password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            // Example teacher record
            pstmt.setInt(1, 101); // teacher_id
            pstmt.setString(2, "Dr. Ananya Sharma"); // full_name
            pstmt.setString(3, "ananya.sharma@example.com"); // email
            pstmt.setString(4, "ananya.s"); // username
            pstmt.setString(5, "securePass123"); // password

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Teacher record inserted successfully!");
            }

            pstmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
