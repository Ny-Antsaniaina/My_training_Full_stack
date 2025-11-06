package org.example.react_spring_boot.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateDatabase {
    private static final String dbUrl = System.getenv("DB_URL");
    private static final String username = System.getenv("DB_USERNAME");
    private static final String password = System.getenv("DB_PASS");

    public static void createDatabase() {
        String dbName = "full_stack";
        try(Connection conn = DriverManager.getConnection(dbUrl,username,password);
        Statement statement = conn.createStatement()) {
            String sql = "CREATE DATABASE " + dbName;
            statement.execute(sql);
            System.out.println("Database " + dbName + " created successfully");
        } catch (SQLException e) {
            if (e.getMessage().contains("already exists")) {
                System.out.println("Database " + dbName + " already exists");
            }else {
                System.out.println("Database " + dbName + " could not be created " + e.getMessage());
            }
        }
    }
}
