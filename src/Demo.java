import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static java.util.prefs.Preferences.userRoot;

public class Demo{
    // Database credentials
    private static final String URL = "jdbc:postgresql://localhost:2022/QuizApp";
    private static final String USER ="postgres";
    private static final String PASSWORD = "1616";

    public static void main(String[] args) {
        Connection conn = null;
        Statement stmt = null;
        try {
            // Load the PostgreSQL JDBC Driver (Optional for modern JDBC versions)
            Class.forName("org.postgresql.Driver");

            // Establish the connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to the PostgreSQL database!");

            // Create a statement object
            stmt = conn.createStatement();

            // Execute a query
            String sql = "SELECT username FROM quiz_results";
            ResultSet rs = stmt.executeQuery(sql);

            // Process the results
            while (rs.next()) {
                String name = rs.getString("username");
                System.out.println(" Name: " + name);
            }

            // Close resources
            rs.close();
            stmt.close();
            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver not found. Include it in your library path.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failure.");
            e.printStackTrace();
        } finally {
            // Ensure resources are closed
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


}
