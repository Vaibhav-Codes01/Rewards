package com.rewards.repository;

import com.rewards.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing Customer entity operations.
 * Extends JpaRepository to provide basic CRUD and pagination features.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    /**
     * Checks if a customer exists with the specified email.
     *
     * @param email Customer email
     * @return true if email exists, otherwise false
     */
    boolean existsByEmail(String email);
}