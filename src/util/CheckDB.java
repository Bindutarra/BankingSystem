import java.sql.*;

public class CheckDB {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bankdb",
                "root",
                "Bindu1936"
            );
            System.out.println("Connected to bankdb!");
            
            // Check users table structure
            Statement stmt = conn.createStatement();
            try {
                ResultSet rs = stmt.executeQuery("DESCRIBE users");
                System.out.println("users columns:");
                while (rs.next()) {
                    System.out.println(" - " + rs.getString("Field") + " (" + rs.getString("Type") + ")");
                }
            } catch (SQLException e) {
                System.out.println("Error describing users table: " + e.getMessage());
            }

            // Check users count
            try {
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
                if (rs.next()) {
                    System.out.println("Number of rows in users: " + rs.getInt(1));
                }
            } catch (SQLException e) {
                System.out.println("Error counting rows in users: " + e.getMessage());
            }

            // Check transactions table structure if it exists
            try {
                ResultSet rs = stmt.executeQuery("DESCRIBE transactions");
                System.out.println("transactions columns:");
                while (rs.next()) {
                    System.out.println(" - " + rs.getString("Field") + " (" + rs.getString("Type") + ")");
                }
            } catch (SQLException e) {
                System.out.println("transactions table does not exist or error: " + e.getMessage());
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
