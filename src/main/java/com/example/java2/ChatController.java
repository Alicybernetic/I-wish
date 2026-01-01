package com.example.java2;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;

import java.io.*;
import java.net.Socket;
import java.util.Optional;

public class ChatController {

    @FXML
    private TextArea chatArea;

    @FXML
    private TextField messageField;

    private PrintWriter out;
    private String username;

    @FXML
    public void initialize() {
        askUsername();
        connectToServer();
    }


    private void askUsername() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Enter Name");
        dialog.setHeaderText("Welcome to Chat Room");
        dialog.setContentText("Enter your name:");
        Optional<String> result = dialog.showAndWait();
        username = result.orElse("Anonymous"); // default if user cancels
    }

    /**
     * Connect to the chat server
     */
    private void connectToServer() {
        try {
            Socket socket = new Socket("localhost", 5555);

            out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            Thread listener = new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        chatArea.appendText(msg + "\n");
                    }
                } catch (IOException e) {
                    chatArea.appendText("Connection closed.\n");
                }
            });

            listener.setDaemon(true);
            listener.start();

        } catch (IOException e) {
            chatArea.appendText("Unable to connect to server.\n");
            e.printStackTrace();
        }
    }


    @FXML
    private void sendMessage() {
        String message = messageField.getText();

        if (!message.isEmpty() && out != null) {
            out.println(username + ": " + message); // prepend username
            messageField.clear();
        }
    }
}
