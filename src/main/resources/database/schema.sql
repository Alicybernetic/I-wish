-- iWish Database Schema
-- MySQL Database Schema for Wish List Features

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS WishDB;
USE WishDB;

-- Create users table if not exists
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create wish_items table
CREATE TABLE IF NOT EXISTS wish_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    item_name VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    description TEXT,
    is_completed BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create contributions table
CREATE TABLE IF NOT EXISTS contributions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    wish_item_id INT NOT NULL,
    contributor_user_id INT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    contributed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (wish_item_id) REFERENCES wish_items(id) ON DELETE CASCADE,
    FOREIGN KEY (contributor_user_id) REFERENCES users(id) ON DELETE NO ACTION
);

-- Create indexes for better performance
CREATE INDEX idx_wish_items_user_id ON wish_items(user_id);
CREATE INDEX idx_contributions_wish_item_id ON contributions(wish_item_id);
CREATE INDEX idx_contributions_contributor_user_id ON contributions(contributor_user_id);
