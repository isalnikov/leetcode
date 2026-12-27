/**
 * LeetCode 1326 — Minimum Number of Taps to Open to Water a Garden (Hard).
 * https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1, -1, 3 + 24 000 случайных тестов n<=8 против перебора подмножеств.
 *
 * ЧТО: сад [0,n], n+1 кранов в точках 0..n; кран i поливает [i-ranges[i],
 * i+ranges[i]] с клипом к [0,n]; минимум кранов для покрытия [0,n] или -1.
 *
 * ПОЧЕМУ: минимальное покрытие отрезка; жадность Jump Game II: maxReach[l] —
 * лучший правый конец для левого l; проход i=0..n-1, farthest; на границе
 * currentEnd: farthest<=i → -1; taps++, currentEnd=farthest. O(n).
 *
 * МИНИ-ПРИМЕР: n=5 ranges=[3,4,1,1,0,0] → 1; n=3 ranges=[0,0,0,0] → -1;
 * n=7 ranges=[1,2,1,0,2,1,0,1] → 3 (0→3, 3→6, 6→7).
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumNumberOfTapsToWaterAGarden {

    /**
     * Жадное покрытие отрезка (Jump Game II).
     */
    public int minTaps(int n, int[] ranges) {
        if (n == 0) {
            return 0;
        }

        int[] maxReach = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int left = Math.max(0, i - ranges[i]);
            int right = Math.min(n, i + ranges[i]);
            maxReach[left] = Math.max(maxReach[left], right);
        }

        int taps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < n; i++) {
            farthest = Math.max(farthest, maxReach[i]);

            if (i == currentEnd) {
                if (farthest <= i) {
                    return -1;
                }
                taps++;
                currentEnd = farthest;
                if (currentEnd >= n) {
                    return taps;
                }
            }
        }

        return currentEnd >= n ? taps : -1;
    }
}
