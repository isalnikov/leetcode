/**
 * LeetCode 1467 — Probability of a Two Boxes Having The Same Number of Distinct Balls (Hard).
 * https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * [1,1] → 1.0, [2,1,1] → 2/3, [1,2,1,2] → 0.6 + 7000 случайных тестов против brute-force.
 *
 * ЧТО: k цветов, balls[i] шаров; 2n шаров случайно делятся на две коробки по n;
 * вероятность равенства числа различных цветов.
 *
 * ПОЧЕМУ: равновероятны подмножества n из 2n; для цвета c выбор x шаров в box1
 * даёт C(c,x) и разность distinct1-distinct2: -1/0/+1; DP по цветам
 * dp[b][d+offset]; favorable=dp[n][offset], total=sum dp[n][d]; long; O(k*n*2k*6).
 *
 * МИНИ-ПРИМЕР: [1,1] → 1.0; [2,1,1] → 4/6 = 2/3; [1,2,1,2] → 0.6.
 * Сложность: O(k*n*(2k+1)*maxBalls) время, O(n*k) память.
 */
package com.isalnikov.leetcode.deepseek;

public class ProbabilityTwoBoxesSameDistinctBalls {

    /**
     * DP по цветам с подсчётом способов и разности числа различных цветов.
     */
    public double getProbability(int[] balls) {
        int k = balls.length;
        int total = 0;
        for (int c : balls) {
            total += c;
        }
        int n = total / 2;
        int offset = k;
        int width = 2 * k + 1;

        long[][] comb = new long[7][7];
        for (int c = 0; c <= 6; c++) {
            comb[c][0] = comb[c][c] = 1;
            for (int x = 1; x < c; x++) {
                comb[c][x] = comb[c - 1][x - 1] + comb[c - 1][x];
            }
        }

        long[][] dp = new long[n + 1][width];
        dp[0][offset] = 1;
        for (int c : balls) {
            long[][] next = new long[n + 1][width];
            for (int b = 0; b <= n; b++) {
                for (int di = 0; di < width; di++) {
                    long ways = dp[b][di];
                    if (ways == 0) {
                        continue;
                    }
                    for (int x = 0; x <= c && b + x <= n; x++) {
                        int delta = (x > 0 ? 1 : 0) - (x < c ? 1 : 0);
                        int ndi = di + delta;
                        if (ndi >= 0 && ndi < width) {
                            next[b + x][ndi] += ways * comb[c][x];
                        }
                    }
                }
            }
            dp = next;
        }

        long favorable = dp[n][offset];
        long all = 0;
        for (int di = 0; di < width; di++) {
            all += dp[n][di];
        }
        return (double) favorable / all;
    }
}
