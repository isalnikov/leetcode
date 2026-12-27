/**
 * LeetCode 629 — K Inverse Pairs Array (Hard).
 * https://leetcode.com/problems/k-inverse-pairs-array/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute n=1..7 (вся дистрибуция инверсий); n=1000,k=1000 → 663677020 (~28.5 мс).
 *
 * ЧТО: число перестановок 1..n с ровно k инверсиями, mod 1e9+7.
 *
 * ПОЧЕМУ: вставка максимума i в перестановку 1..i-1 создаёт t=0..i-1 инверсий
 * (t — число элементов справа), поэтому dp[i][j] = sum_{t=0..min(j,i-1)} dp[i-1][j-t]
 * — скользящее окно длины i. O(n*k), память O(k).
 *
 * КАК: window += prev[j]; if (j-i>=0) window -= prev[j-i]; по MOD.
 *
 * МИНИ-ПРИМЕР n=3: dp[3] = [1,2,2,1], сумма 6 = 3!.
 */
package com.isalnikov.leetcode.deepseek;

public class KInversePairsArray {

    /**
     * Задача: число перестановок 1..n с k инверсиями (mod 1e9+7).
     */
    public int kInversePairs(int n, int k) {
        final int MOD = 1_000_000_007;
        int[] prev = new int[k + 1];
        prev[0] = 1;

        for (int i = 1; i <= n; i++) {
            int[] cur = new int[k + 1];
            long window = 0;

            for (int j = 0; j <= k; j++) {
                window += prev[j];
                if (window >= MOD) window -= MOD;

                if (j - i >= 0) {
                    window -= prev[j - i];
                    if (window < 0) window += MOD;
                }

                cur[j] = (int) window;
            }

            prev = cur;
        }

        return prev[k];
    }
}
