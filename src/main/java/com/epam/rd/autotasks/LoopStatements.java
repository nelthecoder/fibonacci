package com.epam.rd.autotasks;

class LoopStatements {
    public static int sumOfFibonacciNumbers(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be a positive integer");
        }
        if (n == 0) {
            return 0;
        }

        int sum = 0;
        int a = 0; // F(0)
        int b = 1; // F(1)

        for (int i = 0; i < n; i++) {
            sum += a;
            int next = a + b;
            a = b;
            b = next;
        }

        return sum;
    }
}