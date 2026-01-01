package com.example.java2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.effect.Reflection;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        Text text = new Text("Hello Javaaa");
        text.setFont(Font.font("Arial", 50));
        text.setFill(Color.BLUEVIOLET);

        Reflection reflection = new Reflection();
        reflection.setFraction(0.4);
        reflection.setTopOpacity(0.8);
        reflection.setBottomOpacity(0.2);
        text.setEffect(reflection);

        LinearGradient gradient = new LinearGradient(
                0, 0, 0, 1,
                true,
                CycleMethod.NO_CYCLE,
                new Stop(0, Color.SEAGREEN),
                new Stop(0.5, Color.LIGHTGRAY),
                new Stop(1, Color.BLACK)
        );

        StackPane root = new StackPane(text);
        root.setBackground(new Background(
                new BackgroundFill(gradient, null, null)
        ));

        Scene scene = new Scene(root, 400, 400);
        stage.setTitle("Hello JFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}