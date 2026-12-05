package com.concepts.dsa.intermediate.set1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.concepts.dsa.intermediate.SquareRootOfNum;

public class SquareRootOfNumTest {
    private SquareRootOfNum squareRootOfNum;

    @BeforeEach 
    void setUp() {
        squareRootOfNum = new SquareRootOfNum();
    }

    @Test 
    void solveUsingSqrtRoot_shouldReturnFive_forTwentyFive() {
        int result = squareRootOfNum.solveUsingSqrtRoot(25);
        assertEquals(5, result);
    }

    @Test 
    void solveUsingBS_shouldReturnMinusOne_forOneHundredThirtyFour() {
        int result = squareRootOfNum.solveUsingBS(134);
        assertEquals(-1, result);
    }

    @Test
    void solveUsingBS_shouldReturnTwoForFour() {
        assertEquals(2, squareRootOfNum.solveUsingBS(4));
    }

    @Test
    void solveUsingBS_shouldReturnTenForHundred() {
        assertEquals(10, squareRootOfNum.solveUsingBS(100));
    }

    @Test
    void solveUsingBS_shouldReturnMinusOneForNonPerfectSquare() {
        assertEquals(-1, squareRootOfNum.solveUsingBS(1001));
    }

    @Test
    void solveUsingBS_shouldReturnOneForOne() {
        assertEquals(1, squareRootOfNum.solveUsingBS(1));
    }

    @Test
    void solveUsingBS_shouldReturnThreeForNine() {
        assertEquals(3, squareRootOfNum.solveUsingBS(9));
    }

    @Test
    void solveUsingBS_shouldReturnMinusOneForTwo() {
        assertEquals(-1, squareRootOfNum.solveUsingBS(2));
    }
}
