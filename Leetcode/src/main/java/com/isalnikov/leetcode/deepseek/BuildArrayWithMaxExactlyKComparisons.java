/**
 * LeetCode 1420 — Build Array Where You Can Find The Maximum Exactly K Comparisons (Hard).
 * https://leetcode.com/problems/build-array-where-you-can-find-the-maximum-exactly-k-comparisons/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 6, 0, 1 + 215 полных переборов n<=6,m<=5.
 *
 * ЧТО: массивы длины n из 1..m с ровно k обновлениями максимума (первый
 * элемент даёт 1), mod 1e9+7.
 *
 * ПОЧЕМУ: dp[j][c] — максимум j, стоимость c; база dp[j][1]=1; x<=j (j
 * вариантов) без изменений; x>j → (x,c+1); ответ сумма dp[j][k]; O(n*m^2*k).
 *
 * МИНИ-ПРИМЕР: n=2,m=3,k=1 → 1+2+3=6; n=5,m=2,k=3 → 0; n=9,m=1,k=1 → 1.
 * Сложность: O(n*m^2*k) время, O(m*k) память.
 */
package com.isalnikov.leetcode.deepseek;

public class BuildArrayWithMaxExactlyKComparisons {

    /**
     * DP по длине, текущему максимуму и числу обновлений максимума.
     */
    public int numOfArrays(int n, int m, int k) {
        final int MOD = 1_000_000_007;
        if (k == 0) return 0;
        if (k > n) return 0;

        long[][] dp = new long[m + 1][k + 2];
        for (int j = 1; j <= m; j++) dp[j][1] = 1;

        for (int i = 2; i <= n; i++) {
            long[][] dp2 = new long[m + 1][k + 2];
            int cMax = Math.min(i, k);
            for (int j = 1; j <= m; j++) {
                for (int c = 1; c <= cMax; c++) {
                    long ways = dp[j][c];
                    if (ways == 0) continue;
                    dp2[j][c] = (dp2[j][c] + ways * j) % MOD;
                    if (c + 1 <= k) {
                        for (int x = j + 1; x <= m; x++) {
                            dp2[x][c + 1] = (dp2[x][c + 1] + ways) % MOD;
                        }
                    }
                }
            }
            dp = dp2;
        }

        long ans = 0;
        for (int j = 1; j <= m; j++) ans = (ans + dp[j][k]) % MOD;
        return (int) ans;
    }
}
