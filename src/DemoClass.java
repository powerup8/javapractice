import java.sql.*;

public class DemoClass {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/apple?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "";

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database!");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println("Roll No: " + rs.getString("rollno"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Date of Joining: " + rs.getDate("date_of_joining"));
                System.out.println("Branch: " + rs.getString("branch_name"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Address: " + rs.getString("address"));
                System.out.println("Phone: " + rs.getString("phno"));
                System.out.println("Batch: " + rs.getString("batch"));
                System.out.println("--------------------------------------------------");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

