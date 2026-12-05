package com.concepts.dsa.intermediate;

public class FindIsPrime {
    int solve(int num) {
        if (num <= 1) return 0;

        int count = 0;
        for (int i = 1; i * i <= num; i++) {
            if (num % i == 0) {
                count++;

                if (i != num / 2) {
                    count++;
                }
            }
        }

        if (count > 2) {
            return 0;
        }

        return 1;
    }
}
