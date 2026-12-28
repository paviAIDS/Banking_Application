
package com.example.bank;

import java.sql.Connection;

public class DatabaseTest {

    public static void main(String[] args) {

        try (Connection conn = DatabaseConfig.getConnection()) {

            System.out.println("MySQL Connected Successfully!");
            System.out.println("Database: " + conn.getCatalog());

        } catch (Exception e) {

            System.out.println("MySQL Connection Failed!");
            e.printStackTrace();
        }
    }
}
