# iWish Application - Setup and Running Guide

## Prerequisites

1. **MySQL Database** installed and running
2. **Java JDK 11+** installed
3. **JavaFX SDK** (download from https://gluonhq.com/products/javafx/)
4. **MySQL JDBC Driver** (mysql-connector-java.jar)

## Database Setup

### Step 1: Create Database and Tables

Run the `DatabaseSetup.java` utility to automatically create the database and tables:

```bash
# Compile
javac -cp ".;path/to/mysql-connector-java.jar" -d out src/main/java/com/example/java2/DatabaseSetup.java src/main/java/com/example/java2/WISHDBConnection.java

# Run
java -cp "out;path/to/mysql-connector-java.jar" com.example.java2.DatabaseSetup
```

**OR** manually execute the SQL script:
```bash
mysql -u root -p < src/main/resources/database/schema.sql
```

### Step 2: Verify Database Connection

Make sure MySQL is running on `localhost:3306` with:
- Username: `root`
- Password: `123`
- Database: `WishDB`

If your MySQL configuration is different, update `WISHDBConnection.java` accordingly.

## Running the Application

### Step 1: Start the Server

```bash
java -cp "out;path/to/mysql-connector-java.jar" com.example.java2.WishServerMain
```

You should see: `Wish Server started on port 5000...`

### Step 2: Start the Client

```bash
java --module-path "path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml -cp "out;path/to/mysql-connector-java.jar" com.example.java2.ClientMain
```

## Testing the Features

### Task 4: Wish List Management

1. **Register** a new user or **Login** with existing credentials
2. From Dashboard, click **"📝 My Wish List"**
3. Click **"➕ Add Item"**
   - Enter item name (e.g., "Gaming Laptop")
   - Enter price (e.g., "1500")
   - Enter description
   - Click "Add"
4. Select an item and click **"✏️ Edit Item"** to modify it
5. Select an item and click **"🗑️ Delete Item"** to remove it

### Task 6: View Friends' Wish Lists

1. From Dashboard, click **"🎁 Friends' Wish Lists"**
2. Select a friend from the list
3. Click **"👁️ View Wish List"**
4. You'll see all items in their wish list (both pending and completed)

### Task 7: Contribution System

1. While viewing a friend's wish list, select an item
2. Click **"💰 Contribute to Selected Item"**
3. Enter your contribution amount
   - System shows: Price, Already contributed, Remaining
   - Cannot exceed remaining amount
4. Click OK to contribute
5. If total contributions = item price, item is automatically marked as "✅ Completed"

## Project Structure

```
src/main/java/com/example/java2/
├── Models
│   ├── WishItem.java
│   ├── Contribution.java
│   └── UserSession.java
├── DAO (Data Access Objects)
│   ├── WishItemDAO.java
│   └── ContributionDAO.java
├── Server
│   ├── WishServerMain.java
│   ├── ClientHandler.java
│   └── WISHDBConnection.java
├── Client Controllers
│   ├── LoginController.java
│   ├── RegisterController.java
│   ├── DashboardController.java
│   ├── WishListController.java
│   ├── FriendsListController.java
│   └── FriendWishListController.java
└── Utilities
    └── DatabaseSetup.java

src/main/resources/com/example/java2/
├── Login.fxml
├── Register.fxml
├── Dashboard.fxml
├── WishList.fxml
├── FriendsList.fxml
└── FriendWishList.fxml
```

## Troubleshooting

### Database Connection Issues
- Verify MySQL is running: `mysql -u root -p`
- Check username/password in `WISHDBConnection.java`
- Ensure WishDB database exists

### Server Connection Issues
- Make sure server is running before starting client
- Check port 5000 is not in use
- Verify firewall settings

### JavaFX Issues
- Ensure JavaFX SDK is properly installed
- Add correct module path in run command
- Check JavaFX version compatibility with JDK

## Features Implemented

✅ **Task 4**: Create, Update, Delete Wish List
- Add wish items with name, price, description
- Edit existing items
- Delete items
- View personal wish list

✅ **Task 6**: View Friends' Wish Lists
- Browse friends list
- View any friend's wish list
- See all items (completed and pending)

✅ **Task 7**: Contribution System
- Contribute money to friend's wish items
- Multiple friends can contribute to same item
- System tracks all contributions
- Auto-marks item as completed when fully funded
- Validates contribution amounts
# I-wish
# I-wish
