package dao;


import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/tms";
    private static final String USER = "shervin";
    private static final String PASSWORD = "shervin123";

    private static Connection connection = null;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connected!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }
}