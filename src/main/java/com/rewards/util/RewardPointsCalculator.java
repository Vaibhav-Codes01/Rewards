package com.rewards.util;

/**
 * Utility class for calculating reward points based on transaction amount.
 * <p>
 * Reward rules:
 * <ul>
 *     <li>2 points for every dollar spent over $100</li>
 *     <li>1 point for every dollar spent between $50 and $100</li>
 *     <li>No points for spending below $50</li>
 * </ul>
 * <p>
 * Example:
 * <pre>
 *     amount = 120
 *     points = 2 * (120 - 100) + 1 * (100 - 50)
 *            = 40 + 50
 *            = 90
 * </pre>
 */
public final class RewardPointsCalculator {

    // Private constructor to prevent instantiation
    private RewardPointsCalculator() {
    }

    /**
     * Calculates reward points earned for a given transaction amount.
     *
     * @param amount the transaction amount
     * @return the calculated reward points
     */
    public static int calculatePoints(double amount) {
        int points = 0;

        if (amount > 100) {
            points += (amount - 100) * 2;
        }

        if (amount > 50) {
            points += Math.min(amount - 50, 50);
        }

        return points;
    }
}