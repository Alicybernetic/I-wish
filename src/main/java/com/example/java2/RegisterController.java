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

public class RegisterController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    // Called when "Register" button is clicked
    @FXML
    public void register() {
        try {
            Socket socket = new Socket("localhost", 5000); // connect to server
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            // send action type
            out.writeObject("REGISTER");

            // send username, email, and password
            out.writeObject(usernameField.getText());
            out.writeObject(emailField.getText());
            out.writeObject(passwordField.getText());

            // receive response from server
            String response = (String) in.readObject();

            if (response.equals("SUCCESS")) {
                messageLabel.setText("Registered ✅");
                // optionally go to login screen automatically
            } else if (response.equals("USER_EXISTS")) {
                messageLabel.setText("Username or Email already exists ❌");
            }

            socket.close();

        } catch (Exception e) {
            messageLabel.setText("Server Error!");
            e.printStackTrace();
        }
    }

    // Called when "Go to Login" button is clicked
    @FXML
    public void goToLogin() {
        try {
            Stage stage = (Stage) usernameField.getScene().getWindow();
            Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/com/example/java2/Login.fxml")));
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
