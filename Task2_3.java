package com.example.demo2;

import java.util.Arrays;

public class Task2_c_Fibonacci {
    public static void main(String[] args) {
        System.out.println("n;recursive_ms;memo_ms");
        for (int n = 25; n <= 40; n += 3) {
            long t1 = System.nanoTime();
            long f1 = fibRecursive(n);
            long t2 = System.nanoTime();

            long m1 = System.nanoTime();
            long f2 = fibMemo(n);
            long m2 = System.nanoTime();

            double recMs = (t2 - t1) / 1_000_000.0;
            double memMs = (m2 - m1) / 1_000_000.0;
            System.out.printf("%d;%.4f;%.4f%n", n, recMs, memMs);
        }
    }

    public static long fibRecursive(int n) {
        if (n <= 1) return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    public static long fibMemo(int n) {
        long[] memo = new long[n + 1];
        Arrays.fill(memo, -1);
        return fibMemoHelper(n, memo);
    }

    private static long fibMemoHelper(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];
        memo[n] = fibMemoHelper(n - 1, memo) + fibMemoHelper(n - 2, memo);
        return memo[n];
    }
}
