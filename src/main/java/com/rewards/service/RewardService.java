package com.rewards.service;

import com.rewards.dto.TransactionRequest;
import com.rewards.dto.TransactionResponse;
import com.rewards.dto.RewardsSummary;

/**
 * Service interface for handling reward-related operations.
 * Provides methods for creating transactions and retrieving reward summaries.
 */
public interface RewardService {

    /**
     * Creates a new transaction for a customer and calculates reward points.
     *
     * @param request transaction creation request
     * @return saved transaction details with reward points
     */
    TransactionResponse createTransaction(TransactionRequest request);

    /**
     * Retrieves reward summary (monthly and total) for a given customer.
     *
     * @param customerId ID of the customer
     * @return summary of reward points
     */
    RewardsSummary getRewardsSummary(Long customerId);
}