package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconfig {
    private static final String URL = "jdbc:mysql://localhost:3306/garage";
    private static final String USER = "root";
    private static final String PASSWORD = "Akshat@2710";

    public static Connection getConnection() throws SQLException {       // we created it as static so it can be called without creating any object of the class
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
