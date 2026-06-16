package com.p1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.p1.service.RewardServiceImpl;

@SpringBootTest
class AssignmentProjectApplicationTests {

    private final RewardServiceImpl service =
            new RewardServiceImpl();

    @Test
    @DisplayName("Should calculate reward points correctly")
    void testRewardCalculation() {

        assertEquals(0,
                service.calculatePoints(45));

        assertEquals(30,
                service.calculatePoints(80));

        assertEquals(90,
                service.calculatePoints(120));

        assertEquals(250,
                service.calculatePoints(200));
    }

    @Test
    @DisplayName("Should calculate reward points for boundary values")
    void testRewardCalculationBoundaryValues() {

        assertEquals(0,
                service.calculatePoints(50));

        assertEquals(1,
                service.calculatePoints(51));

        assertEquals(50,
                service.calculatePoints(100));

        assertEquals(52,
                service.calculatePoints(101));
    }
}