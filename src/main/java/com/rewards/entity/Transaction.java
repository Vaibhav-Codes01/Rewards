package com.rewards.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Represents a single purchase transaction made by a customer.
 * Reward points are calculated at the time of creation and stored permanently.
 *
 * This entity is mapped to the 'transactions' table in the database.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transactions")
public class Transaction {

    /**
     * Primary key for the transaction entity.
     * Auto-generated identity value.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The customer who made the transaction.
     * Many transactions can belong to one customer.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    /**
     * The purchase amount for this transaction.
     */
    @Column(nullable = false)
    private Double amount;

    /**
     * The date on which the transaction occurred.
     */
    @Column(nullable = false)
    private LocalDate transactionDate;

    /**
     * Reward points earned for this transaction.
     * This value is stored rather than recalculated to preserve historical accuracy.
     */
    @Column(nullable = false)
    private Integer rewardPoints;
}
