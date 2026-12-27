/**
 * LeetCode 1416 — Restore The Array (Hard).
 * https://leetcode.com/problems/restore-the-array/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1, 0, 8, 1 + 10 000 случайных тестов n<=10 против brute-force.
 *
 * ЧТО: строка цифр s (n<=1e5), k<=1e9; число разбиений на числа в [1,k]
 * без ведущих нулей mod 1e9+7.
 *
 * ПОЧЕМУ: dp[i] — число разбиений суффикса s[i..n-1]; dp[n]=1; при s[i]=='0'
 * dp[i]=0; иначе накапливаем val по j, break при val>k, dp[i]+=dp[j+1];
 * k<=1e9 → <=10 цифр → O(n*10).
 *
 * МИНИ-ПРИМЕР: "1000",10000 → 1; "1000",10 → 0; "1317",2000 → 8;
 * "2020",30 → 1.
 * Сложность: O(n*10) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class RestoreTheArray {

    /**
     * DP справа налево с ограничением длины числа.
     */
    public int numberOfArrays(String s, int k) {
        final int MOD = 1_000_000_007;
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[n] = 1;

        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '0') {
                dp[i] = 0;
                continue;
            }

            long val = 0;
            for (int j = i; j < n; j++) {
                val = val * 10 + (s.charAt(j) - '0');
                if (val > k) {
                    break;
                }
                dp[i] = (dp[i] + dp[j + 1]) % MOD;
            }
        }

        return dp[0];
    }
}
