
package com.cybersecurity;

import java.sql.Connection;

public class TestDatabase {

    public static void main(String[] args) {

        try {
            Connection connection =
                    DatabaseConnection.getConnection();

            System.out.println("MySQL Connected Successfully!");

            connection.close();

        } catch (Exception e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
    }
}
