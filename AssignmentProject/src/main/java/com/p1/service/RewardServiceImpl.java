package com.p1.service;

import com.p1.dto.CustomerRewardDTO;
import com.p1.dto.MonthlyRewardDTO;
import com.p1.dto.TransactionDTO;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RewardServiceImpl implements RewardService {

    @Override
    public List<CustomerRewardDTO> calculateRewards(
            List<TransactionDTO> transactions) {

        validateTransactions(transactions);

        Map<Long, List<TransactionDTO>> customerMap =
                groupByCustomer(transactions);

        return buildCustomerRewards(customerMap);
    }

    private void validateTransactions(
            List<TransactionDTO> transactions) {

        if (transactions == null || transactions.isEmpty()) {
            throw new IllegalArgumentException(
                    "Transaction list cannot be null or empty");
        }

        for (TransactionDTO tx : transactions) {

            if (tx.getCustomerId() == null) {
                throw new IllegalArgumentException(
                        "Customer Id is required");
            }

            if (tx.getCustomerName() == null
                    || tx.getCustomerName().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Customer Name is required");
            }

            if (tx.getAmount() == null
                    || tx.getAmount() <= 0) {

                throw new IllegalArgumentException(
                        "Amount must be greater than zero");
            }

            if (tx.getTransactionDate() == null) {
                throw new IllegalArgumentException(
                        "Transaction Date is required");
            }
        }
    }

    private Map<Long, List<TransactionDTO>> groupByCustomer(
            List<TransactionDTO> transactions) {

        return transactions.stream()
                .collect(Collectors.groupingBy(
                        TransactionDTO::getCustomerId));
    }

    private List<CustomerRewardDTO> buildCustomerRewards(
            Map<Long, List<TransactionDTO>> customerMap) {

        List<CustomerRewardDTO> response =
                new ArrayList<>();

        for (Map.Entry<Long, List<TransactionDTO>> entry
                : customerMap.entrySet()) {

            response.add(buildCustomerReward(entry));
        }

        return response;
    }

    private CustomerRewardDTO buildCustomerReward(
            Map.Entry<Long, List<TransactionDTO>> entry) {

        CustomerRewardDTO dto =
                new CustomerRewardDTO();

        int totalReward = 0;

        List<MonthlyRewardDTO> monthlyRewards =
                new ArrayList<>();

        Map<Month, List<TransactionDTO>> monthMap =
                groupByMonth(entry.getValue());

        for (Map.Entry<Month, List<TransactionDTO>> monthEntry
                : monthMap.entrySet()) {

            int monthlyPoints =
                    calculateMonthlyPoints(
                            monthEntry.getValue());

            totalReward += monthlyPoints;

            monthlyRewards.add(
                    new MonthlyRewardDTO(
                            monthEntry.getKey().toString(),
                            monthlyPoints));
        }

        dto.setCustomerId(entry.getKey());

        dto.setCustomerName(
                entry.getValue().get(0)
                        .getCustomerName());

        dto.setMonthlyRewards(monthlyRewards);

        dto.setTotalRewardPoints(totalReward);

        return dto;
    }

    private Map<Month, List<TransactionDTO>> groupByMonth(
            List<TransactionDTO> transactions) {

        return transactions.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getTransactionDate().getMonth(),
                        TreeMap::new,
                        Collectors.toList()));
    }

    private int calculateMonthlyPoints(
            List<TransactionDTO> transactions) {

        return transactions.stream()
                .mapToInt(tx ->
                        calculatePoints(tx.getAmount()))
                .sum();
    }

    public int calculatePoints(double amount) {

        if (amount <= 50) {
            return 0;
        }

        if (amount <= 100) {
            return (int) (amount - 50);
        }

        return (int) ((amount - 100) * 2 + 50);
    }
}