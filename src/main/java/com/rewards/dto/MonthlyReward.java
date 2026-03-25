package com.rewards.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Represents reward points earned by a customer for a specific month.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyReward {

    private String month;  // Example: "JANUARY", "FEBRUARY"
    private Integer points;
}