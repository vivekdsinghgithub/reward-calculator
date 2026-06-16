package com.p1.controller;

import com.p1.dto.CustomerRewardDTO;
import com.p1.dto.TransactionDTO;
import com.p1.service.RewardService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RewardController {

    private final RewardService rewardService;

    // ✅ Normal API
    @PostMapping("/rewards")
    public List<CustomerRewardDTO> calculateRewards(
            @RequestBody @Valid List<TransactionDTO> transactions) {

        return rewardService.calculateRewards(transactions);
    }

    // ✅ Date range API (fixed date parsing issue)
    @PostMapping("/rewards/date-range")
    public List<CustomerRewardDTO> calculateRewardsByDateRange(

            @RequestParam 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate,

            @RequestBody @Valid List<TransactionDTO> transactions) {

        List<TransactionDTO> filteredTransactions =
                transactions.stream()
                        .filter(t ->
                                !t.getTransactionDate().isBefore(startDate)
                                && !t.getTransactionDate().isAfter(endDate))
                        .toList();

        return rewardService.calculateRewards(filteredTransactions);
    }
}