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

public class FriendWishListController {

    @FXML
    private Label friendNameLabel;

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
    private int friendId;
    private String friendName;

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
    }

    public void setFriendInfo(int friendId, String friendName) {
        this.friendId = friendId;
        this.friendName = friendName;
        friendNameLabel.setText(friendName + "'s Wish List 🎁");
        loadFriendWishList();
    }

    private void loadFriendWishList() {
        try {
            Socket socket = new Socket("localhost", 5000);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            out.writeObject("GET_FRIEND_WISHLIST");
            out.writeObject(friendId);

            @SuppressWarnings("unchecked")
            List<WishItem> items = (List<WishItem>) in.readObject();

            if (items != null) {
                wishItems.clear();
                wishItems.addAll(items);
                wishListTable.setItems(wishItems);
            }

            socket.close();

        } catch (Exception e) {
            showAlert("Error", "Failed to load friend's wish list: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void contribute() {
        WishItem selected = wishListTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Warning", "Please select an item to contribute to!");
            return;
        }

        if (selected.isCompleted()) {
            showAlert("Info", "This item is already fully funded!");
            return;
        }

        // Get total contributions so far
        BigDecimal totalContributed = getTotalContributions(selected.getId());
        BigDecimal remaining = selected.getPrice().subtract(totalContributed);

        if (remaining.compareTo(BigDecimal.ZERO) <= 0) {
            showAlert("Info", "This item is already fully funded!");
            return;
        }

        // Create contribution dialog
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Contribute to Gift");
        dialog.setHeaderText("Contribute to: " + selected.getItemName());
        dialog.setContentText("Price: $" + selected.getPrice() + "\n" +
                "Already contributed: $" + totalContributed + "\n" +
                "Remaining: $" + remaining + "\n\n" +
                "Enter your contribution amount:");

        Optional<String> result = dialog.showAndWait();

        result.ifPresent(amountStr -> {
            try {
                BigDecimal amount = new BigDecimal(amountStr);

                if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                    showAlert("Error", "Amount must be greater than zero!");
                    return;
                }

                if (amount.compareTo(remaining) > 0) {
                    showAlert("Error", "Amount exceeds remaining needed!\nRemaining: $" + remaining);
                    return;
                }

                // Send contribution to server
                sendContribution(selected.getId(), amount);

            } catch (NumberFormatException e) {
                showAlert("Error", "Invalid amount format!");
            }
        });
    }

    private BigDecimal getTotalContributions(int wishItemId) {
        BigDecimal total = BigDecimal.ZERO;
        try {
            total = ContributionDAO.getTotalContributions(wishItemId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    private void sendContribution(int wishItemId, BigDecimal amount) {
        try {
            Socket socket = new Socket("localhost", 5000);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            Contribution contribution = new Contribution(wishItemId, UserSession.getInstance().getUserId(), amount);

            out.writeObject("CONTRIBUTE");
            out.writeObject(contribution);

            String response = (String) in.readObject();

            if (response.equals("SUCCESS")) {
                showAlert("Success", "Thank you for your contribution! 🎉\n" +
                        "You contributed $" + amount + " to " + friendName + "'s wish!");
                loadFriendWishList(); // Refresh the list
            } else {
                showAlert("Error", "Failed to process contribution!");
            }

            socket.close();

        } catch (Exception e) {
            showAlert("Error", "Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void back() {
        try {
            Stage stage = (Stage) wishListTable.getScene().getWindow();
            Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/com/example/java2/FriendsList.fxml")));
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
