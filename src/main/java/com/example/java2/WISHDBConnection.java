package com.example.java2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class WISHDBConnection {

    private static Connection con;

    // Method to get a connection
    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {

                // MySQL connection URL
                String url = "jdbc:mysql://localhost:3306/WishDB?" +
                        "useSSL=false&" +
                        "allowPublicKeyRetrieval=true&" +
                        "serverTimezone=UTC";

                String user = "root"; // MySQL username
                String password = "123"; // MySQL password

                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                con = DriverManager.getConnection(url, user, password);
                System.out.println("Connected to MySQL successfully!");
            }
        } catch (SQLException e) {
            System.err.println("Error connecting to MySQL:");
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
        return con;
    }

    // Optional: Close the connection
    public static void closeConnection() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("Connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing MySQL connection:");
            e.printStackTrace();
        }
    }
}
