package com.p1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MonthlyRewardDTO {

    private String month;
    private Integer rewardPoints;
}