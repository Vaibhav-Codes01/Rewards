package com.rewards.controller;

import com.rewards.dto.TransactionRequest;
import com.rewards.dto.TransactionResponse;
import com.rewards.exception.InvalidTransactionException;
import com.rewards.service.RewardService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsible for handling transaction-related API endpoints.
 * Provides an endpoint for creating new customer transactions.
 */
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final RewardService rewardService;

    public TransactionController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    /**
     * Creates a new transaction for a customer.
     *
     * @param request validated transaction request payload
     * @return created transaction with reward points
     */
    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @Valid @RequestBody TransactionRequest request) {

        if (request.getAmount() <= 0) {
            throw new InvalidTransactionException("Transaction amount must be greater than zero.");
        }

        TransactionResponse response = rewardService.createTransaction(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}