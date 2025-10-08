import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertTimeTable {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/apple";
        String username = "root";
        String password = ""; // Leave empty for XAMPP

        try {
        	 Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, username, password);

            String sql = "INSERT INTO TimeTable (academicYear, Year, branch_name, sem, day, period1, period2, period3, period4, period5, period6) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            // Sample data
            pstmt.setString(1, "2025-2026");
            pstmt.setInt(2, 3); // Year
            pstmt.setString(3, "CSE");
            pstmt.setInt(4, 2); // Semester
            pstmt.setString(5, "Monday"); // Day

            // Subjects (example)
            pstmt.setString(6, "322");
            pstmt.setString(7, "333");
            pstmt.setString(8, "355");
            pstmt.setString(9, "362");
            pstmt.setString(10, "377");
            pstmt.setString(11, "311");

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Timetable record inserted successfully.");
            }

            pstmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

