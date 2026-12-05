package com.concepts.dsa.intermediate.set1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FindPerfectNumberTest {
    private FindPerfectNumber findPerfectNumber;

    @BeforeEach 
    void setUp() {
        findPerfectNumber = new FindPerfectNumber();
    }

    @Test 
    void solve_shouldReturnZero_forTwentyEight() {
        int result = findPerfectNumber.solve(28);
        assertEquals(1, result);
    }
    @Test
    void solve_shouldReturnZeroForOne() {
        assertEquals(0, findPerfectNumber.solve(1));
    }

    @Test
    void solve_shouldReturnZeroForFour() {
        assertEquals(0, findPerfectNumber.solve(4));
    }

    @Test
    void solve_shouldReturnOneForSix() {
        assertEquals(1, findPerfectNumber.solve(6));
    }

    @Test
    void solve_shouldReturnOneForTwentyEight() {
        assertEquals(1, findPerfectNumber.solve(28));
    }

    @Test
    void solve_shouldReturnZeroForTwelve() {
        assertEquals(0, findPerfectNumber.solve(12));
    }

    @Test
    void solve_shouldReturnZeroForLargeNonPerfectNumber() {
        assertEquals(0, findPerfectNumber.solve(1000000));
    }


}
