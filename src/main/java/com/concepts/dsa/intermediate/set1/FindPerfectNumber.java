package com.concepts.dsa.intermediate.set1;

public class FindPerfectNumber {
    public int solve(int n) {
        if (n == 1) {
            return 0;
        }

        int sum = 1;

        for (int i = 2; i <= n / i; i++) {

            if (n % i == 0) {

                sum += i;

                if (i != n / i) {
                    sum += n / i;
                }
            }
        }

        return sum == n ? 1 : 0;

    }
}
