package com.p1.dto;
import lombok.Data;

import java.util.List;

@Data
public class CustomerRewardDTO {

    private Long customerId;
    private String customerName;

    private List<MonthlyRewardDTO> monthlyRewards;

    private Integer totalRewardPoints;
}