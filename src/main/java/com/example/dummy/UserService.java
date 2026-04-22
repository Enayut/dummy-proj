package com.example.dummy;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserService {
    
    // Hardcoded password
    private static final String PWD = "superSecretPassword123!";
    private static final String URL = "jdbc:mysql://localhost:3306/db";
    private static final String USER = "admin";
    
    public UserService() {}

    public void authenticateUser(String username, String password) {
        if (password.equals(PWD)) { // String literal on right side, hardcoded credential
            System.out.println("Authenticated!"); // System.out usage instead of logger
        } else {
            System.out.println("Failed");
        }
    }

    public void unsafeDatabaseQuery(String username) {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PWD);
            Statement stmt = conn.createStatement();
            
            // SQL injection vulnerability
            String query = "SELECT * FROM users WHERE name = '" + username + "'";
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                System.out.println("User: " + rs.getString("name"));
            }
            
            // Resource leak (Not closing Statement/ResultSet)
        } catch (SQLException e) {
            e.printStackTrace(); // Use of printStackTrace instead of logger
        } finally {
            try {
                if (conn != null) {
                    conn.close(); // Not using try-with-resources
                }
            } catch (SQLException ex) {
                // Completely ignored exception
            }
        }
    }
    
    public void processUserData(String id, String name, String email, String phone, String address, String zip, String country) {
        // Method with too many parameters
        String a = null;
        if (a.equals("null_check")) { // Null pointer exception
            System.out.println(a);
        }
    }
}
