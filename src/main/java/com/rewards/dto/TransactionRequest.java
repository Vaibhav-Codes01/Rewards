package com.rewards.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

/**
 * Represents the request body for creating a new transaction.
 * Contains necessary fields such as customer ID, transaction amount, and date.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {

    /**
     * ID of the customer making the transaction.
     */
    @NotNull(message = "Customer ID cannot be null")
    private Long customerId;

    /**
     * Total purchase amount. Must be positive.
     */
    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    /**
     * The date of the transaction.
     */
    @NotNull(message = "Transaction date cannot be null")
    private LocalDate transactionDate;
}