package com.rewards.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

/**
 * Represents a detailed rewards summary for a customer.
 * Includes monthly rewards and total reward points.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RewardsSummary {

    private Long customerId;
    private String customerName;

    /**
     * List of monthly reward breakdowns.
     */
    private List<MonthlyReward> monthlyRewards;

    /**
     * Total reward points across the selected period.
     */
    private Integer totalRewards;
}