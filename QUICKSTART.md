# iWish - Quick Start Guide

## What's Been Implemented

✅ **Task 4: Wish List Management**
- Add, edit, delete wish list items
- Each item has: name, price, description
- Status tracking (Pending/Completed)

✅ **Task 6: View Friends' Wish Lists**
- Browse all friends
- View any friend's complete wish list
- See all items (both completed and pending)

✅ **Task 7: Contribution System**
- Contribute money to friends' wish items
- Multiple friends can contribute to same item
- Auto-marks item as completed when fully funded
- Tracks all contributions in database

## Quick Setup

### 1. Database Setup (MySQL)

**Option A: Automatic (Recommended)**
```bash
# Make sure MySQL is running first!
# Then run the database setup utility
java -cp "out;path/to/mysql-connector-java.jar" com.example.java2.DatabaseSetup
```

**Option B: Manual**
```bash
mysql -u root -p < src/main/resources/database/schema.sql
```

### 2. Start Server
```bash
java -cp "out;path/to/mysql-connector-java.jar" com.example.java2.WishServerMain
```

### 3. Start Client
```bash
java --module-path "path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml -cp "out;path/to/mysql-connector-java.jar" com.example.java2.ClientMain
```

## Quick Test

1. **Register** two users (User A and User B)
2. **Login as User B**, add a wish item: "Laptop", $1000
3. **Logout, login as User A**
4. Go to **"Friends' Wish Lists"** → Select User B → **"View Wish List"**
5. Select "Laptop" → Click **"Contribute"** → Enter $500
6. **Logout, login as User B** → Contribute another $500
7. Item should now show **"✅ Completed"**

## Important Files

### Configuration
- `WISHDBConnection.java` - Database connection (update MySQL credentials here)

### Run These
- `DatabaseSetup.java` - Creates database and tables
- `WishServerMain.java` - Starts the server (port 5000)
- `ClientMain.java` - Starts the client application

### Documentation
- `README.md` - Full setup and troubleshooting guide
- `walkthrough.md` - Complete implementation details

## Need Help?

Check `README.md` for:
- Detailed setup instructions
- Troubleshooting common issues
- Complete feature testing guide
- Project structure overview
