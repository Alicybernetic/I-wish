package com.example.java2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FriendsListController {

    @FXML
    private ListView<String> friendsListView;

    private ObservableList<String> friendsList = FXCollections.observableArrayList();
    private List<Integer> friendIds = new ArrayList<>();

    @FXML
    public void initialize() {
        loadFriends();
    }

    private void loadFriends() {
        try {
            Connection con = WISHDBConnection.getConnection();

            // Get list of friends (assuming friends table exists)
            // For now, we'll get all users except current user as a simple implementation
            String sql = "SELECT id, username FROM users WHERE id != ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, UserSession.getInstance().getUserId());

            ResultSet rs = ps.executeQuery();

            friendsList.clear();
            friendIds.clear();

            while (rs.next()) {
                friendIds.add(rs.getInt("id"));
                friendsList.add(rs.getString("username"));
            }

            friendsListView.setItems(friendsList);

            rs.close();
            ps.close();

        } catch (Exception e) {
            showAlert("Error", "Failed to load friends: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void viewWishList() {
        int selectedIndex = friendsListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex < 0) {
            showAlert("Warning", "Please select a friend!");
            return;
        }

        int friendId = friendIds.get(selectedIndex);
        String friendName = friendsList.get(selectedIndex);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/java2/FriendWishList.fxml"));
            Scene scene = new Scene(loader.load());

            FriendWishListController controller = loader.getController();
            controller.setFriendInfo(friendId, friendName);

            Stage stage = (Stage) friendsListView.getScene().getWindow();
            stage.setScene(scene);

        } catch (Exception e) {
            showAlert("Error", "Failed to load friend's wish list: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void backToDashboard() {
        try {
            Stage stage = (Stage) friendsListView.getScene().getWindow();
            Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/com/example/java2/Dashboard.fxml")));
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
