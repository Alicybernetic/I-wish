package com.example.java2;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private javafx.scene.control.Label welcomeLabel;

    @FXML
    public void initialize() {
        // Set welcome message with username
        if (UserSession.getInstance().isLoggedIn()) {
            welcomeLabel.setText("Welcome, " + UserSession.getInstance().getUsername() + "!");
        }
    }

    @FXML
    public void openMyWishList() {
        try {
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/com/example/java2/WishList.fxml")));
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void openFriendsWishLists() {
        try {
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/com/example/java2/FriendsList.fxml")));
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void logout() {
        try {
            UserSession.getInstance().clearSession();
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/com/example/java2/Login.fxml")));
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
