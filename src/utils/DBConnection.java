package src.utils;

import java.sql.*;

public class DBConnection {
    private static Connection conn = null;
    public static Connection getConnection() throws SQLException {
        if (conn == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/habitat_tracker", "root", "mysql"
                );
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return conn;
    }
}
