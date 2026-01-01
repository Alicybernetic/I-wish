package com.example.java2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    // Called when "Login" button is clicked
    @FXML
    public void login() {
        try {
            Socket socket = new Socket("localhost", 5000); // connect to server
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            // send action type
            out.writeObject("LOGIN");

            // send username and password
            out.writeObject(usernameField.getText());
            out.writeObject(passwordField.getText());

            // receive response from server
            String response = (String) in.readObject();

            if (response.equals("LOGIN_SUCCESS")) {
                // Read user data from server
                int userId = (Integer) in.readObject();
                String username = (String) in.readObject();
                String email = (String) in.readObject();

                // Store user session
                UserSession.getInstance().setUserData(userId, username, email);

                messageLabel.setText("Welcome 🎉");

                // Load Dashboard
                Stage stage = (Stage) usernameField.getScene().getWindow();
                Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/com/example/java2/Dashboard.fxml")));
                stage.setScene(scene);
            } else {
                messageLabel.setText("Login Failed ❌");
            }

            socket.close();

        } catch (Exception e) {
            messageLabel.setText("Server Error!");
            e.printStackTrace();
        }
    }

    // Called when "Go to Register" button is clicked
    @FXML
    public void goToRegister() {
        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();
            Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/com/example/java2/Register.fxml")));
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
