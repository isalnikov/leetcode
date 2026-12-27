/**
 * LeetCode 829 — Consecutive Numbers Sum (Hard).
 * https://leetcode.com/problems/consecutive-numbers-sum/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2, 3, 4 + перебор n=1..100000 против брутфорса.
 *
 * ЧТО: число способов представить n (1..1e9) суммой k>=1 подряд идущих
 * положительных целых.
 *
 * ПОЧЕМУ: сумма a..a+k-1 = k*(2a+k-1)/2 = n → a = (n - k(k-1)/2)/k;
 * для каждого k единственное a; k(k+1)/2 <= n → k <= O(sqrt n).
 *
 * КАК: for k=1.. пока k(k+1)/2<=n (long): rest = n - k(k-1)/2;
 * если rest>0 && rest%k==0 → ans++.
 *
 * МИНИ-ПРИМЕР: n=9: k=1 [9]; k=2 [4,5]; k=3 [2,3,4]; k(k+1)/2=10>9 стоп → 3.
 * Сложность: O(sqrt n) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class ConsecutiveNumbersSum {

    /**
     * Перебор длины серии k с проверкой делимости.
     */
    public int consecutiveNumbersSum(int n) {
        int ans = 0;
        for (long k = 1; k * (k + 1) / 2 <= n; k++) {
            long rest = n - k * (k - 1) / 2;
            if (rest > 0 && rest % k == 0) {
                ans++;
            }
        }
        return ans;
    }
}
