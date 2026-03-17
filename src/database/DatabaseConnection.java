package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // PostgreSQL connection URL
    private static final String URL = "jdbc:postgresql://localhost:5432/gym";
    private static final String USER = "postgres"; // your PostgreSQL username
    private static final String PASSWORD = "Khalid2005&"; // your PostgreSQL password

    // Get connection
    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            return conn;
        } catch (SQLException e) {
            System.out.println("Connection error: " + e.getMessage());
            return null;
        }
    }

    // Close connection
    public static void closeConnection(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}