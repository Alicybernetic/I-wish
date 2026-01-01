package com.example.java2;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Model class representing a contribution to a wish item
 */
public class Contribution implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int wishItemId;
    private int contributorUserId;
    private String contributorUsername;
    private BigDecimal amount;
    private LocalDateTime contributedAt;

    // Constructors
    public Contribution() {
    }

    public Contribution(int wishItemId, int contributorUserId, BigDecimal amount) {
        this.wishItemId = wishItemId;
        this.contributorUserId = contributorUserId;
        this.amount = amount;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getWishItemId() {
        return wishItemId;
    }

    public void setWishItemId(int wishItemId) {
        this.wishItemId = wishItemId;
    }

    public int getContributorUserId() {
        return contributorUserId;
    }

    public void setContributorUserId(int contributorUserId) {
        this.contributorUserId = contributorUserId;
    }

    public String getContributorUsername() {
        return contributorUsername;
    }

    public void setContributorUsername(String contributorUsername) {
        this.contributorUsername = contributorUsername;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getContributedAt() {
        return contributedAt;
    }

    public void setContributedAt(LocalDateTime contributedAt) {
        this.contributedAt = contributedAt;
    }

    @Override
    public String toString() {
        return "Contribution{" +
                "id=" + id +
                ", wishItemId=" + wishItemId +
                ", contributorUserId=" + contributorUserId +
                ", contributorUsername='" + contributorUsername + '\'' +
                ", amount=" + amount +
                ", contributedAt=" + contributedAt +
                '}';
    }
}
