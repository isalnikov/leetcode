/**
 * LeetCode 891 — Sum of Subsequence Widths (Hard).
 * https://leetcode.com/problems/sum-of-subsequence-widths/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример 6 + 6000 случайных тестов n<=12 против перебора 2^n.
 *
 * ЧТО: сумма (max-min) по всем подпоследовательностям (наборы индексов)
 * по модулю 1e9+7.
 *
 * ПОЧЕМУ: сортируем; nums[i] — максимум в 2^i подпоследовательностях и
 * минимум в 2^(n-1-i); вклад = nums[i]*(2^i - 2^(n-1-i)); сумма вкладов
 * (линейность: max +(-min)). Степени 2 по модулю, long.
 *
 * МИНИ-ПРИМЕР: [2,1,3] → sorted [1,2,3]: 1*(1-4) + 2*(2-2) + 3*(4-1)
 *   = -3 + 0 + 9 = 6.
 * Сложность: O(n log n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class SumOfSubsequenceWidths {

    /**
     * Сортировка + вклад 2^i (max) и 2^(n-1-i) (min).
     */
    public int sumSubseqWidths(int[] nums) {
        final long MOD = 1_000_000_007L;
        Arrays.sort(nums);
        int n = nums.length;
        long[] pow2 = new long[n];
        pow2[0] = 1;
        for (int i = 1; i < n; i++) {
            pow2[i] = (pow2[i - 1] * 2) % MOD;
        }
        long ans = 0;
        for (int i = 0; i < n; i++) {
            long waysAsMax = pow2[i];
            long waysAsMin = pow2[n - 1 - i];
            ans = (ans + nums[i] * (waysAsMax - waysAsMin)) % MOD;
        }
        return (int) ((ans + MOD) % MOD);
    }
}
