package com.rewards.service.impl;

import com.rewards.dto.TransactionRequest;
import com.rewards.dto.TransactionResponse;
import com.rewards.dto.RewardsSummary;
import com.rewards.entity.Customer;
import com.rewards.entity.Transaction;
import com.rewards.exception.CustomerNotFoundException;
import com.rewards.repository.CustomerRepository;
import com.rewards.repository.TransactionRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for RewardServiceImpl.
 */
public class RewardServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private RewardServiceImpl rewardService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateTransactionSuccess() {
        Customer customer = new Customer(1L, "John", "john@test.com", null);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        TransactionRequest request = new TransactionRequest(1L, 120.0, LocalDate.now());

        Transaction savedTransaction = new Transaction(
                10L, customer, 120.0, LocalDate.now(), 90
        );

        when(transactionRepository.save(any(Transaction.class)))
                .thenReturn(savedTransaction);

        TransactionResponse response = rewardService.createTransaction(request);

        assertEquals(10L, response.getTransactionId());
        assertEquals(90, response.getRewardPoints());
    }

    @Test
    void testCreateTransactionCustomerNotFound() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        TransactionRequest request =
                new TransactionRequest(99L, 100.0, LocalDate.now());

        assertThrows(CustomerNotFoundException.class,
                () -> rewardService.createTransaction(request));
    }

    @Test
    void testGetRewardsSummary() {
        Customer customer = new Customer(1L, "John", "john@test.com", null);
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        LocalDate now = LocalDate.now();

        // Mock 3 months of transactions
        when(transactionRepository.findByCustomerAndTransactionDateBetween(
                eq(customer), any(LocalDate.class), any(LocalDate.class)
        )).thenReturn(List.of(new Transaction(1L, customer, 120.0, now, 90)));

        RewardsSummary summary = rewardService.getRewardsSummary(1L);

        assertEquals(1L, summary.getCustomerId());
        assertEquals(3, summary.getMonthlyRewards().size());
        assertTrue(summary.getTotalRewards() > 0);
    }
}