/**
 * LeetCode 1526 — Minimum Number of Increments on Subarrays to Form a Target Array (Hard).
 * https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 4, 7 + 5200 случайных тестов против точного BFS-перебора.
 *
 * ЧТО: target n<=1e5 (>=0); старт из нулей; +1 на подотрезке; минимум операций.
 *
 * ПОЧЕМУ: ответ = target[0] + sum max(0, target[i]-target[i-1]); подъёмы
 * требуют новых операций, спады бесплатны; достигается слоями; O(n).
 *
 * МИНИ-ПРИМЕР: [1,2,3,2,1] → 3; [3,1,1,2] → 4; [3,1,5,4,2] → 7.
 * Сложность: O(n) время, O(1) доп. память.
 */
package com.isalnikov.leetcode.deepseek;

public class MinIncrementsOnSubarraysToFormTarget {

    /**
     * Сумма положительных подъёмов массива.
     */
    public int minNumberOperations(int[] target) {
        long ops = target[0];
        for (int i = 1; i < target.length; i++) {
            if (target[i] > target[i - 1]) {
                ops += target[i] - target[i - 1];
            }
        }
        return (int) ops;
    }
}
