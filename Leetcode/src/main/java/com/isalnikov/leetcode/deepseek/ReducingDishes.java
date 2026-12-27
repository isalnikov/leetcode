/**
 * LeetCode 1402 — Reducing Dishes (Hard).
 * https://leetcode.com/problems/reducing-dishes/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 14, 20, 0 + 10 000 случайных массивов n<=8 против bitmask-DP.
 *
 * ЧТО: n блюд; выбрать подмножество и порядок; блюдо на позиции i даёт
 * i*satisfaction; максимум суммы; пустой выбор → 0.
 *
 * ПОЧЕМУ: выбранные блюда по возрастанию; для размера k — k наибольших
 * (суффикс); идём справа налево, прирост = suffixSum; пока >0 добавляем,
 * иначе break; O(n log n).
 *
 * МИНИ-ПРИМЕР: [-1,-8,0,5,-9] → sort [-9,-8,-1,0,5]: 5(ans5) → 5(ans10) →
 * 4(ans14) → -4 stop → 14; [4,3,2] → 20; [-1,-4,-5] → 0.
 * Сложность: O(n log n) время, O(1) доп. память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class ReducingDishes {

    /**
     * Сортировка по возрастанию + проход справа налево с суффиксной суммой.
     */
    public int maxSatisfaction(int[] satisfaction) {
        Arrays.sort(satisfaction);
        long ans = 0;
        long suffix = 0;
        for (int i = satisfaction.length - 1; i >= 0; i--) {
            suffix += satisfaction[i];
            if (suffix > 0) {
                ans += suffix;
            } else {
                break;
            }
        }
        return (int) ans;
    }
}
