
package com.cybersecurity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/cyber_security_db";

    private static final String USER = "cyberuser";

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (PASSWORD == null || PASSWORD.isEmpty()) {
            throw new SQLException(
                    "DB_PASSWORD environment variable is not set!"
            );
        }

        return DriverManager.getConnection(
                URL, USER, PASSWORD
        );
    }
}
