/**
 * LeetCode 1671 — Minimum Number of Removals to Make Mountain Array (Hard).
 * https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 0, 3 + 7000 случайных тестов n<=12 против полного перебора подпоследовательностей.
 *
 * ЧТО: удалить минимум элементов, чтобы оставшаяся подпоследовательность была
 * строгой горой (строго вверх до пика, затем строго вниз, длина >= 3).
 *
 * ПОЧЕМУ: максимизируем длину горной подпоследовательности; для вершины i:
 * inc[i] — LIS, заканчивающаяся в i; dec[i] — LDS, начинающаяся в i;
 * длина горы = inc[i] + dec[i] - 1; вершина внутренняя (inc[i]>1 && dec[i]>1);
 * ответ n - best; O(n^2).
 *
 * МИНИ-ПРИМЕР: [1,3,1] → 0; [2,1,1,5,6,2,3,1] → 3.
 * Сложность: O(n^2) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumNumberOfRemovalsToMakeMountainArray {

    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;
        int[] inc = new int[n];
        int[] dec = new int[n];

        for (int i = 0; i < n; i++) {
            inc[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    inc[i] = Math.max(inc[i], inc[j] + 1);
                }
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            dec[i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[i]) {
                    dec[i] = Math.max(dec[i], dec[j] + 1);
                }
            }
        }

        int best = 0;
        for (int i = 0; i < n; i++) {
            if (inc[i] > 1 && dec[i] > 1) {
                best = Math.max(best, inc[i] + dec[i] - 1);
            }
        }
        return n - best;
    }
}
