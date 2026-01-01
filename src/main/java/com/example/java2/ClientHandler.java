package com.example.java2;

import java.io.*;
import java.net.Socket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class ClientHandler extends Thread {

    private Socket socket;
    private ObjectInputStream in;
    private ObjectOutputStream out;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            // Initialize streams
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());

            // Read the action from client
            String action = ((String) in.readObject()).trim();

            if (action.equalsIgnoreCase("REGISTER")) {
                handleRegister();
            } else if (action.equalsIgnoreCase("LOGIN")) {
                handleLogin();
            } else if (action.equalsIgnoreCase("ADD_WISH_ITEM")) {
                handleAddWishItem();
            } else if (action.equalsIgnoreCase("UPDATE_WISH_ITEM")) {
                handleUpdateWishItem();
            } else if (action.equalsIgnoreCase("DELETE_WISH_ITEM")) {
                handleDeleteWishItem();
            } else if (action.equalsIgnoreCase("GET_MY_WISHLIST")) {
                handleGetMyWishlist();
            } else if (action.equalsIgnoreCase("GET_FRIEND_WISHLIST")) {
                handleGetFriendWishlist();
            } else if (action.equalsIgnoreCase("CONTRIBUTE")) {
                handleContribute();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleRegister() {
        try {
            String username = ((String) in.readObject()).trim();
            String email = ((String) in.readObject()).trim();
            String password = ((String) in.readObject()).trim();

            Connection con = WISHDBConnection.getConnection();

            // 1. Check if username or email already exists
            String checkSql = "SELECT id FROM users WHERE username=? OR email=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, username);
            checkPs.setString(2, email);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                // User or email exists
                out.writeObject("USER_EXISTS");
                return;
            }

            // 2. Insert new user
            String insertSql = "INSERT INTO users(username, email, password) VALUES(?, ?, ?)";
            PreparedStatement insertPs = con.prepareStatement(insertSql);
            insertPs.setString(1, username);
            insertPs.setString(2, email);
            insertPs.setString(3, password);

            insertPs.executeUpdate();

            // Send success response to client
            out.writeObject("SUCCESS");

        } catch (Exception e) {
            e.printStackTrace();
            try {
                out.writeObject("ERROR");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void handleLogin() {
        try {
            String username = ((String) in.readObject()).trim();
            String password = ((String) in.readObject()).trim();

            Connection con = WISHDBConnection.getConnection();
            String sql = "SELECT id, email FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("id");
                String email = rs.getString("email");
                out.writeObject("LOGIN_SUCCESS");
                out.writeObject(userId);
                out.writeObject(username);
                out.writeObject(email);
            } else {
                out.writeObject("LOGIN_FAILED");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleAddWishItem() {
        try {
            WishItem item = (WishItem) in.readObject();
            boolean success = WishItemDAO.addWishItem(item);
            out.writeObject(success ? "SUCCESS" : "FAILED");
        } catch (Exception e) {
            e.printStackTrace();
            try {
                out.writeObject("ERROR");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void handleUpdateWishItem() {
        try {
            WishItem item = (WishItem) in.readObject();
            boolean success = WishItemDAO.updateWishItem(item);
            out.writeObject(success ? "SUCCESS" : "FAILED");
        } catch (Exception e) {
            e.printStackTrace();
            try {
                out.writeObject("ERROR");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void handleDeleteWishItem() {
        try {
            int itemId = (Integer) in.readObject();
            int userId = (Integer) in.readObject();
            boolean success = WishItemDAO.deleteWishItem(itemId, userId);
            out.writeObject(success ? "SUCCESS" : "FAILED");
        } catch (Exception e) {
            e.printStackTrace();
            try {
                out.writeObject("ERROR");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void handleGetMyWishlist() {
        try {
            int userId = (Integer) in.readObject();
            List<WishItem> wishList = WishItemDAO.getWishListByUserId(userId);
            out.writeObject(wishList);
        } catch (Exception e) {
            e.printStackTrace();
            try {
                out.writeObject(null);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void handleGetFriendWishlist() {
        try {
            int friendUserId = (Integer) in.readObject();
            List<WishItem> wishList = WishItemDAO.getWishListByUserId(friendUserId);
            out.writeObject(wishList);
        } catch (Exception e) {
            e.printStackTrace();
            try {
                out.writeObject(null);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void handleContribute() {
        try {
            Contribution contribution = (Contribution) in.readObject();
            boolean success = ContributionDAO.addContribution(contribution);
            out.writeObject(success ? "SUCCESS" : "FAILED");
        } catch (Exception e) {
            e.printStackTrace();
            try {
                out.writeObject("ERROR");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
