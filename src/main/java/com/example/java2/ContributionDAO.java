package com.example.java2;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Contribution operations
 */
public class ContributionDAO {

    /**
     * Add a contribution to a wish item
     * Automatically marks item as completed if fully funded
     */
    public static boolean addContribution(Contribution contribution) {
        try {
            Connection con = WISHDBConnection.getConnection();

            // First, check if adding this contribution would exceed the item price
            WishItem item = WishItemDAO.getWishItemById(contribution.getWishItemId());
            if (item == null) {
                System.err.println("Wish item not found!");
                return false;
            }

            BigDecimal totalContributed = getTotalContributions(contribution.getWishItemId());
            BigDecimal newTotal = totalContributed.add(contribution.getAmount());

            if (newTotal.compareTo(item.getPrice()) > 0) {
                System.err.println("Contribution exceeds remaining amount needed!");
                return false;
            }

            // Add the contribution
            String sql = "INSERT INTO contributions(wish_item_id, contributor_user_id, amount) VALUES(?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, contribution.getWishItemId());
            ps.setInt(2, contribution.getContributorUserId());
            ps.setBigDecimal(3, contribution.getAmount());

            int result = ps.executeUpdate();
            ps.close();

            // Check if item is now fully funded
            if (result > 0 && WishItemDAO.isFullyFunded(contribution.getWishItemId())) {
                WishItemDAO.markAsCompleted(contribution.getWishItemId());
            }

            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get total contributions for a wish item
     */
    public static BigDecimal getTotalContributions(int wishItemId) {
        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "SELECT COALESCE(SUM(amount), 0) as total FROM contributions WHERE wish_item_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, wishItemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                BigDecimal total = rs.getBigDecimal("total");
                rs.close();
                ps.close();
                return total;
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return BigDecimal.ZERO;
    }

    /**
     * Get all contributions for a specific wish item
     */
    public static List<Contribution> getContributionsByWishItemId(int wishItemId) {
        List<Contribution> contributions = new ArrayList<>();

        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "SELECT c.*, u.username FROM contributions c " +
                    "JOIN users u ON c.contributor_user_id = u.id " +
                    "WHERE c.wish_item_id=? ORDER BY c.contributed_at DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, wishItemId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Contribution contribution = new Contribution();
                contribution.setId(rs.getInt("id"));
                contribution.setWishItemId(rs.getInt("wish_item_id"));
                contribution.setContributorUserId(rs.getInt("contributor_user_id"));
                contribution.setContributorUsername(rs.getString("username"));
                contribution.setAmount(rs.getBigDecimal("amount"));
                contribution.setContributedAt(rs.getTimestamp("contributed_at").toLocalDateTime());

                contributions.add(contribution);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return contributions;
    }

    /**
     * Get all contributions made by a specific user
     */
    public static List<Contribution> getContributionsByUserId(int userId) {
        List<Contribution> contributions = new ArrayList<>();

        try {
            Connection con = WISHDBConnection.getConnection();
            String sql = "SELECT c.*, u.username FROM contributions c " +
                    "JOIN users u ON c.contributor_user_id = u.id " +
                    "WHERE c.contributor_user_id=? ORDER BY c.contributed_at DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Contribution contribution = new Contribution();
                contribution.setId(rs.getInt("id"));
                contribution.setWishItemId(rs.getInt("wish_item_id"));
                contribution.setContributorUserId(rs.getInt("contributor_user_id"));
                contribution.setContributorUsername(rs.getString("username"));
                contribution.setAmount(rs.getBigDecimal("amount"));
                contribution.setContributedAt(rs.getTimestamp("contributed_at").toLocalDateTime());

                contributions.add(contribution);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return contributions;
    }
}
