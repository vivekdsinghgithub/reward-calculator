package com.p1.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransactionDTO {

    @NotNull(message = "Customer Id is required")
    private Long customerId;

    @NotBlank(message = "Customer Name is required")
    private String customerName;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than zero")
    private Double amount;

    @NotNull(message = "Transaction Date is required")
    private LocalDate transactionDate;
}