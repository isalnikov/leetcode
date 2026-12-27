/**
 * LeetCode 956 — Tallest Billboard (Hard).
 * https://leetcode.com/problems/tallest-billboard/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 6, 10, 0 + 1500 случайных тестов n<=12 против перебора 3^n.
 *
 * ЧТО: rods n<=20, <=1000; два непересекающихся подмножества равной суммы;
 * максимизировать сумму; вернуть 0 если нельзя.
 *
 * ПОЧЕМУ: DP по разнице d = длинная - короткая: dp[d] = макс. высота меньшей
 * стороны (dp[0]=0, -1 недостижимо). Для стержня x: пропустить; на длинную
 * (d+x, h); на короткую (x<=d: d-x, h+x; иначе x-d, h+d). Ответ dp[0].
 *
 * МИНИ-ПРИМЕР: [1,2,3,6]: после 1,2,3 появляется dp[6]=0 и dp[0]=3;
 *   при x=6 из d=6: x<=d → d=0, h=6 → ответ 6.
 *   [1,2,3,4,5,6] → 10; [1,2] → 0.
 * Сложность: O(n*S) время, O(S) память; S<=20000.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class TallestBillboard {

    /**
     * DP по разнице высот сторон.
     */
    public int tallestBillboard(int[] rods) {
        int sum = 0;
        for (int x : rods) {
            sum += x;
        }

        int[] dp = new int[sum + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int x : rods) {
            int[] next = Arrays.copyOf(dp, dp.length);
            for (int d = 0; d <= sum; d++) {
                if (dp[d] < 0) {
                    continue;
                }
                if (d + x <= sum) {
                    next[d + x] = Math.max(next[d + x], dp[d]);
                }
                if (x <= d) {
                    next[d - x] = Math.max(next[d - x], dp[d] + x);
                } else {
                    next[x - d] = Math.max(next[x - d], dp[d] + d);
                }
            }
            dp = next;
        }
        return dp[0];
    }
}
