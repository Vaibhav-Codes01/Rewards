package com.rewards.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Represents a customer within the rewards system.
 * A customer may have multiple purchase transactions associated with them.
 *
 * This entity is mapped to the 'customers' table in the database.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {

    /**
     * Primary key for the customer entity.
     * Auto-generated identity value.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the customer.
     * This field is required.
     */
    @Column(nullable = false)
    private String name;

    /**
     * Email of the customer.
     * Must be unique.
     */
    @Column(nullable = false, unique = true)
    private String email;

    /**
     * The list of transactions associated with the customer.
     * This is a One-to-Many relationship.
     */
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transaction> transactions;
}