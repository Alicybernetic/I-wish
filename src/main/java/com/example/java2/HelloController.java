package com.example.java2;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.FileChooser;

import java.io.*;
import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    private TextArea textArea;

    @FXML
    private MenuItem newItem;

    @FXML
    private MenuItem openItem;

    @FXML
    private MenuItem saveItem;

    @FXML
    private MenuItem exitItem;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        newItem.setAccelerator(
                new KeyCodeCombination(KeyCode.N, KeyCombination.CONTROL_DOWN)
        );

        openItem.setAccelerator(
                new KeyCodeCombination(KeyCode.O, KeyCombination.CONTROL_DOWN)
        );

        saveItem.setAccelerator(
                new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN)
        );

        exitItem.setAccelerator(
                new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN)
        );
    }



    @FXML
    private void newFile() {
        textArea.clear();
        //clear the path of the file
    }


    @FXML
    private void openFile() {
        FileChooser chooser = new FileChooser();
        File file = chooser.showOpenDialog(null);

        if (file != null) {
            try (FileInputStream fis = new FileInputStream(file)) {
                textArea.setText(new String(fis.readAllBytes()));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    @FXML
    private void saveFile() {
        FileChooser chooser = new FileChooser();
        File file = chooser.showSaveDialog(null);

        if (file != null) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(textArea.getText());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void exitApp() {
        System.exit(0);
    }



    @FXML
    private void cut() {
        textArea.cut();
    }

    @FXML
    private void copy() {
        textArea.copy();
    }

    @FXML
    private void paste() {
        textArea.paste();
    }

    @FXML
    private void delete() {
        textArea.replaceSelection("");
    }

    @FXML
    private void selectAll() {
        textArea.selectAll();
    }



    @FXML
    private void about() {
        textArea.setText(
                "JavaFX Text Editor\n" +
                        "File → Open (Low-Level Stream)\n" +
                        "File → Save (High-Level Stream)"
        );
    }
}
