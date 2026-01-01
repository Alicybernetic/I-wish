package com.example.java2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.net.Socket;
import java.util.List;
import java.util.Optional;

public class WishListController {

    @FXML
    private TableView<WishItem> wishListTable;

    @FXML
    private TableColumn<WishItem, String> nameColumn;

    @FXML
    private TableColumn<WishItem, BigDecimal> priceColumn;

    @FXML
    private TableColumn<WishItem, String> descriptionColumn;

    @FXML
    private TableColumn<WishItem, String> statusColumn;

    private ObservableList<WishItem> wishItems = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Set up table columns
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        statusColumn.setCellValueFactory(cellData -> {
            String status = cellData.getValue().isCompleted() ? "✅ Completed" : "⏳ Pending";
            return new javafx.beans.property.SimpleStringProperty(status);
        });

        // Load wish list from server
        loadWishList();
    }

    private void loadWishList() {
        try {
            Socket socket = new Socket("localhost", 5000);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            out.writeObject("GET_MY_WISHLIST");
            out.writeObject(UserSession.getInstance().getUserId());

            @SuppressWarnings("unchecked")
            List<WishItem> items = (List<WishItem>) in.readObject();

            if (items != null) {
                wishItems.clear();
                wishItems.addAll(items);
                wishListTable.setItems(wishItems);
            }

            socket.close();

        } catch (Exception e) {
            showAlert("Error", "Failed to load wish list: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void addItem() {
        try {
            // Create dialog for adding item
            Dialog<WishItem> dialog = new Dialog<>();
            dialog.setTitle("Add Wish Item");
            dialog.setHeaderText("Add a new item to your wish list");

            ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

            // Create form fields
            TextField nameField = new TextField();
            nameField.setPromptText("Item Name");
            TextField priceField = new TextField();
            priceField.setPromptText("Price");
            TextArea descField = new TextArea();
            descField.setPromptText("Description");
            descField.setPrefRowCount(3);

            javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.add(new Label("Name:"), 0, 0);
            grid.add(nameField, 1, 0);
            grid.add(new Label("Price:"), 0, 1);
            grid.add(priceField, 1, 1);
            grid.add(new Label("Description:"), 0, 2);
            grid.add(descField, 1, 2);

            dialog.getDialogPane().setContent(grid);

            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == addButtonType) {
                    try {
                        String name = nameField.getText();
                        BigDecimal price = new BigDecimal(priceField.getText());
                        String desc = descField.getText();

                        WishItem item = new WishItem(UserSession.getInstance().getUserId(), name, price, desc);
                        return item;
                    } catch (NumberFormatException e) {
                        showAlert("Error", "Invalid price format!");
                        return null;
                    }
                }
                return null;
            });

            Optional<WishItem> result = dialog.showAndWait();

            result.ifPresent(item -> {
                if (item != null) {
                    addItemToServer(item);
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addItemToServer(WishItem item) {
        try {
            Socket socket = new Socket("localhost", 5000);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            out.writeObject("ADD_WISH_ITEM");
            out.writeObject(item);

            String response = (String) in.readObject();

            if (response.equals("SUCCESS")) {
                showAlert("Success", "Item added successfully!");
                loadWishList(); // Refresh the list
            } else {
                showAlert("Error", "Failed to add item!");
            }

            socket.close();

        } catch (Exception e) {
            showAlert("Error", "Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void editItem() {
        WishItem selected = wishListTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Warning", "Please select an item to edit!");
            return;
        }

        if (selected.isCompleted()) {
            showAlert("Warning", "Cannot edit completed items!");
            return;
        }

        try {
            // Create dialog for editing item
            Dialog<WishItem> dialog = new Dialog<>();
            dialog.setTitle("Edit Wish Item");
            dialog.setHeaderText("Edit your wish item");

            ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

            // Create form fields with current values
            TextField nameField = new TextField(selected.getItemName());
            TextField priceField = new TextField(selected.getPrice().toString());
            TextArea descField = new TextArea(selected.getDescription());
            descField.setPrefRowCount(3);

            javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.add(new Label("Name:"), 0, 0);
            grid.add(nameField, 1, 0);
            grid.add(new Label("Price:"), 0, 1);
            grid.add(priceField, 1, 1);
            grid.add(new Label("Description:"), 0, 2);
            grid.add(descField, 1, 2);

            dialog.getDialogPane().setContent(grid);

            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == saveButtonType) {
                    try {
                        selected.setItemName(nameField.getText());
                        selected.setPrice(new BigDecimal(priceField.getText()));
                        selected.setDescription(descField.getText());
                        return selected;
                    } catch (NumberFormatException e) {
                        showAlert("Error", "Invalid price format!");
                        return null;
                    }
                }
                return null;
            });

            Optional<WishItem> result = dialog.showAndWait();

            result.ifPresent(item -> {
                if (item != null) {
                    updateItemOnServer(item);
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateItemOnServer(WishItem item) {
        try {
            Socket socket = new Socket("localhost", 5000);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            out.writeObject("UPDATE_WISH_ITEM");
            out.writeObject(item);

            String response = (String) in.readObject();

            if (response.equals("SUCCESS")) {
                showAlert("Success", "Item updated successfully!");
                loadWishList(); // Refresh the list
            } else {
                showAlert("Error", "Failed to update item!");
            }

            socket.close();

        } catch (Exception e) {
            showAlert("Error", "Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void deleteItem() {
        WishItem selected = wishListTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Warning", "Please select an item to delete!");
            return;
        }

        Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
        confirmDialog.setTitle("Confirm Delete");
        confirmDialog.setHeaderText("Delete Wish Item");
        confirmDialog.setContentText("Are you sure you want to delete \"" + selected.getItemName() + "\"?");

        Optional<ButtonType> result = confirmDialog.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            deleteItemFromServer(selected);
        }
    }

    private void deleteItemFromServer(WishItem item) {
        try {
            Socket socket = new Socket("localhost", 5000);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            out.writeObject("DELETE_WISH_ITEM");
            out.writeObject(item.getId());
            out.writeObject(UserSession.getInstance().getUserId());

            String response = (String) in.readObject();

            if (response.equals("SUCCESS")) {
                showAlert("Success", "Item deleted successfully!");
                loadWishList(); // Refresh the list
            } else {
                showAlert("Error", "Failed to delete item!");
            }

            socket.close();

        } catch (Exception e) {
            showAlert("Error", "Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void backToDashboard() {
        try {
            Stage stage = (Stage) wishListTable.getScene().getWindow();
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
