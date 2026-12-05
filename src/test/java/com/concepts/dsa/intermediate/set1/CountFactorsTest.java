package com.concepts.dsa.intermediate.set1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.concepts.dsa.intermediate.CountFactors;

public class CountFactorsTest {
    private CountFactors countFactors;

    @BeforeEach
    void setUp() {
        countFactors = new CountFactors();
    }

    @Test
    void solve_shouldReturnOneForOne() {
        int factors = countFactors.solve(1);
        assertEquals(1, factors);
    }

    @Test
    void solve_shouldReturnTwoForPrimeNumber() {
        int factors = countFactors.solve(5);
        assertEquals(2, factors);
    }

    @Test
    void solve_shouldReturnFourForTen() {
        int factors = countFactors.solve(10);
        assertEquals(4, factors);
    }

    @Test
    void solve_shouldReturnFiveForPerfectSquare() {
        int factors = countFactors.solve(16);
        assertEquals(5, factors);
    }

    @Test
    void solve_shouldReturnNineForThirtySix() {
        int factors = countFactors.solve(36);
        assertEquals(9, factors);
    }

    @Test
    void solve_shouldReturnEightForThirty() {
        int factors = countFactors.solve(30);
        assertEquals(8, factors);
    }
}
