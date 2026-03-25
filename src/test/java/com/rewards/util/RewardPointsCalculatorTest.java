package com.rewards.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for RewardPointsCalculator utility class.
 */
public class RewardPointsCalculatorTest {

    @Test
    void testCalculatePointsAbove100() {
        assertEquals(90, RewardPointsCalculator.calculatePoints(120));
    }

    @Test
    void testCalculatePointsBetween50And100() {
        assertEquals(25, RewardPointsCalculator.calculatePoints(75));
    }

    @Test
    void testCalculatePointsBelow50() {
        assertEquals(0, RewardPointsCalculator.calculatePoints(40));
    }

    @Test
    void testCalculatePointsExactly100() {
        assertEquals(50, RewardPointsCalculator.calculatePoints(100));
    }

    @Test
    void testCalculatePointsExactly50() {
        assertEquals(0, RewardPointsCalculator.calculatePoints(50));
    }
}