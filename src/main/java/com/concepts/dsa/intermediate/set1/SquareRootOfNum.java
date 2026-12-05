package com.concepts.dsa.intermediate;

public class SquareRootOfNum {
    public int solveUsingSqrtRoot(int num) {
        for (int i = 1; i * i <= num; i++) {
            if (i * i == num) {
                return i;
            }
        }

        return -1;
    }

    public int solveUsingBS(int num) {
        int low = 1;
        int high = num;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long sqrt = (long)(mid * mid);

            if (sqrt == num) {
                return mid;
            } else if (sqrt < num) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
