package com.rewards.service.impl;

import com.rewards.dto.MonthlyReward;
import com.rewards.dto.RewardsSummary;
import com.rewards.dto.TransactionRequest;
import com.rewards.dto.TransactionResponse;
import com.rewards.entity.Customer;
import com.rewards.entity.Transaction;
import com.rewards.exception.CustomerNotFoundException;
import com.rewards.repository.CustomerRepository;
import com.rewards.repository.TransactionRepository;
import com.rewards.service.RewardService;
import com.rewards.util.RewardPointsCalculator;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of RewardService for managing transactions and calculating reward points.
 */
@Service
@Transactional
public class RewardServiceImpl implements RewardService {

    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    public RewardServiceImpl(CustomerRepository customerRepository,
                             TransactionRepository transactionRepository) {
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public TransactionResponse createTransaction(TransactionRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer with ID " + request.getCustomerId() + " not found."));

        int points = RewardPointsCalculator.calculatePoints(request.getAmount());

        Transaction transaction = new Transaction();
        transaction.setCustomer(customer);
        transaction.setAmount(request.getAmount());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setRewardPoints(points);

        Transaction saved = transactionRepository.save(transaction);

        return new TransactionResponse(
                saved.getId(),
                customer.getId(),
                saved.getAmount(),
                saved.getTransactionDate(),
                saved.getRewardPoints()
        );
    }

    @Override
    public RewardsSummary getRewardsSummary(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer with ID " + customerId + " not found."));

        LocalDate today = LocalDate.now();

        // Last 3 months dynamically (no hardcoding)
        List<MonthlyReward> monthlyRewards = new ArrayList<>();
        int total = 0;

        for (int i = 0; i < 3; i++) {
            YearMonth yearMonth = YearMonth.from(today).minusMonths(i);
            LocalDate start = yearMonth.atDay(1);
            LocalDate end = yearMonth.atEndOfMonth();

            List<Transaction> list =
                    transactionRepository.findByCustomerAndTransactionDateBetween(
                            customer, start, end);

            int monthPoints = list.stream()
                    .mapToInt(Transaction::getRewardPoints)
                    .sum();

            total += monthPoints;

            monthlyRewards.add(new MonthlyReward(
                    yearMonth.getMonth().name(),
                    monthPoints
            ));
        }

        return new RewardsSummary(
                customer.getId(),
                customer.getName(),
                monthlyRewards,
                total
        );
    }
}