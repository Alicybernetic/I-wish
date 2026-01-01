package com.example.java2;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void main(String[] args) {
        try {
            Connection con = WISHDBConnection.getConnection();
            Statement stmt = con.createStatement();

            // Create database if not exists
            System.out.println("Creating database if not exists...");
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS WishDB");
            stmt.executeUpdate("USE WishDB");
            System.out.println("✓ Database ready!");

            // Create users table if not exists
            System.out.println("Creating users table if not exists...");
            String createUsers = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "username VARCHAR(255) NOT NULL UNIQUE, " +
                    "email VARCHAR(255) NOT NULL UNIQUE, " +
                    "password VARCHAR(255) NOT NULL, " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
            stmt.executeUpdate(createUsers);
            System.out.println("✓ users table ready!");

            System.out.println("Creating wish_items table...");
            String createWishItems = "CREATE TABLE IF NOT EXISTS wish_items (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "user_id INT NOT NULL, " +
                    "item_name VARCHAR(255) NOT NULL, " +
                    "price DECIMAL(10, 2) NOT NULL, " +
                    "description TEXT, " +
                    "is_completed BOOLEAN DEFAULT FALSE, " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE)";
            stmt.executeUpdate(createWishItems);
            System.out.println("✓ wish_items table created successfully!");

            System.out.println("Creating contributions table...");
            String createContributions = "CREATE TABLE IF NOT EXISTS contributions (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "wish_item_id INT NOT NULL, " +
                    "contributor_user_id INT NOT NULL, " +
                    "amount DECIMAL(10, 2) NOT NULL, " +
                    "contributed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (wish_item_id) REFERENCES wish_items(id) ON DELETE CASCADE, " +
                    "FOREIGN KEY (contributor_user_id) REFERENCES users(id) ON DELETE NO ACTION)";
            stmt.executeUpdate(createContributions);
            System.out.println("✓ contributions table created successfully!");

            System.out.println("Creating indexes...");
            try {
                stmt.executeUpdate("CREATE INDEX idx_wish_items_user_id ON wish_items(user_id)");
            } catch (Exception e) {
                System.out.println("Index idx_wish_items_user_id already exists or error: " + e.getMessage());
            }
            try {
                stmt.executeUpdate("CREATE INDEX idx_contributions_wish_item_id ON contributions(wish_item_id)");
            } catch (Exception e) {
                System.out.println("Index idx_contributions_wish_item_id already exists or error: " + e.getMessage());
            }
            try {
                stmt.executeUpdate(
                        "CREATE INDEX idx_contributions_contributor_user_id ON contributions(contributor_user_id)");
            } catch (Exception e) {
                System.out.println(
                        "Index idx_contributions_contributor_user_id already exists or error: " + e.getMessage());
            }
            System.out.println("✓ Indexes created successfully!");

            System.out.println("\n✓✓✓ Database setup completed successfully! ✓✓✓");

            stmt.close();
            WISHDBConnection.closeConnection();

        } catch (Exception e) {
            System.err.println("Error setting up database:");
            e.printStackTrace();
        }
    }
}
