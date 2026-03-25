package com.rewards.controller;

import com.rewards.dto.RewardsSummary;
import com.rewards.service.RewardService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsible for retrieving reward-related summaries.
 * Provides an endpoint to fetch a customer's monthly and total reward points.
 */
@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    /**
     * Retrieves reward summary for a specific customer.
     *
     * @param customerId id of the customer
     * @return reward summary including monthly and total reward points
     */
    @GetMapping("/{customerId}")
    public ResponseEntity<RewardsSummary> getRewardsSummary(@PathVariable Long customerId) {
        RewardsSummary summary = rewardService.getRewardsSummary(customerId);
        return ResponseEntity.ok(summary);
    }
}