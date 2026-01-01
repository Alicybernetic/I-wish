package com.example.java2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ChatClientApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/java2/ChatClient.fxml")
        );


        stage.setScene(new Scene(loader.load(), 400, 300));
        stage.setTitle("Chat Room");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
