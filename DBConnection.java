import java.sql.*;

public class DBConnection {
    static final String URL = "jdbc:mysql://localhost:3306/db_viewer"; // Change if your DB name is different
    static final String USER = "root";  // Your MySQL username
    static final String PASS = "Appu@123";  // Your MySQL password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
