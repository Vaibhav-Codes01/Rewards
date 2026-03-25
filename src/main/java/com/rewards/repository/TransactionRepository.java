package com.rewards.repository;

import com.rewards.entity.Transaction;
import com.rewards.entity.Customer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for managing Transaction entity operations.
 * Provides access to stored customer transactions.
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    /**
     * Retrieves all transactions for a customer between specific dates.
     *
     * @param customer the customer
     * @param start    start date (inclusive)
     * @param end      end date (inclusive)
     * @return list of transactions
     */
    List<Transaction> findByCustomerAndTransactionDateBetween(Customer customer, LocalDate start, LocalDate end);

    /**
     * Retrieves all transactions for a customer.
     *
     * @param customer the customer
     * @return list of transactions
     */
    List<Transaction> findByCustomer(Customer customer);
}