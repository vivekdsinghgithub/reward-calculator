package com.p1.service;

import com.p1.dto.CustomerRewardDTO;
import com.p1.dto.TransactionDTO;

import java.util.List;

public interface RewardService {

    List<CustomerRewardDTO> calculateRewards(
            List<TransactionDTO> transactions);
}