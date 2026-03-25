package com.rewards.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

/**
 * Represents the response returned after a transaction is successfully created.
 * Includes transaction ID, transaction date, amount, and calculated reward points.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private Long transactionId;
    private Long customerId;
    private Double amount;
    private LocalDate transactionDate;
    private Integer rewardPoints;
}