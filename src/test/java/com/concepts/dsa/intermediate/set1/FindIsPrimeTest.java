package com.concepts.dsa.intermediate.set1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.concepts.dsa.intermediate.FindIsPrime;

public class FindIsPrimeTest {
    private FindIsPrime findIsPrime;

    @BeforeEach 
    void setUp() {
        findIsPrime = new FindIsPrime();
    }

    @Test 
    void solve_shouldReturnOneForFive() {
        int result = findIsPrime.solve(5);
        assertEquals(1, result);
    }

    @Test 
    void solve_shouldReturnZeroForOne() {
        int result = findIsPrime.solve(1);
        assertEquals(0, result);
    }
}
