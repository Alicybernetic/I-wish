package com.example.java2;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for WishItem operations
 */
public class WishItemDAO {

    /**
     * Add a new wish item to the database
     */
    public static boolean addWishItem(WishItem item) {
        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "INSERT INTO wish_items(user_id, item_name, price, description) VALUES(?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, item.getUserId());
            ps.setString(2, item.getItemName());
            ps.setBigDecimal(3, item.getPrice());
            ps.setString(4, item.getDescription());

            int result = ps.executeUpdate();
            ps.close();
            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Update an existing wish item
     */
    public static boolean updateWishItem(WishItem item) {
        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "UPDATE wish_items SET item_name=?, price=?, description=? WHERE id=? AND user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, item.getItemName());
            ps.setBigDecimal(2, item.getPrice());
            ps.setString(3, item.getDescription());
            ps.setInt(4, item.getId());
            ps.setInt(5, item.getUserId());

            int result = ps.executeUpdate();
            ps.close();
            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete a wish item
     */
    public static boolean deleteWishItem(int itemId, int userId) {
        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "DELETE FROM wish_items WHERE id=? AND user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, itemId);
            ps.setInt(2, userId);

            int result = ps.executeUpdate();
            ps.close();
            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get all wish items for a specific user
     */
    public static List<WishItem> getWishListByUserId(int userId) {
        List<WishItem> wishList = new ArrayList<>();

        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "SELECT * FROM wish_items WHERE user_id=? ORDER BY created_at DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                WishItem item = new WishItem();
                item.setId(rs.getInt("id"));
                item.setUserId(rs.getInt("user_id"));
                item.setItemName(rs.getString("item_name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setDescription(rs.getString("description"));
                item.setCompleted(rs.getBoolean("is_completed"));
                item.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                wishList.add(item);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return wishList;
    }

    /**
     * Get a specific wish item by ID
     */
    public static WishItem getWishItemById(int itemId) {
        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "SELECT * FROM wish_items WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, itemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                WishItem item = new WishItem();
                item.setId(rs.getInt("id"));
                item.setUserId(rs.getInt("user_id"));
                item.setItemName(rs.getString("item_name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setDescription(rs.getString("description"));
                item.setCompleted(rs.getBoolean("is_completed"));
                item.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                rs.close();
                ps.close();
                return item;
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Mark a wish item as completed
     */
    public static boolean markAsCompleted(int itemId) {
        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "UPDATE wish_items SET is_completed=TRUE WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, itemId);

            int result = ps.executeUpdate();
            ps.close();
            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Check if an item is fully funded
     */
    public static boolean isFullyFunded(int itemId) {
        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "SELECT wi.price, COALESCE(SUM(c.amount), 0) as total_contributed " +
                    "FROM wish_items wi " +
                    "LEFT JOIN contributions c ON wi.id = c.wish_item_id " +
                    "WHERE wi.id = ? " +
                    "GROUP BY wi.id, wi.price";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, itemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                BigDecimal price = rs.getBigDecimal("price");
                BigDecimal totalContributed = rs.getBigDecimal("total_contributed");

                rs.close();
                ps.close();

                return totalContributed.compareTo(price) >= 0;
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
