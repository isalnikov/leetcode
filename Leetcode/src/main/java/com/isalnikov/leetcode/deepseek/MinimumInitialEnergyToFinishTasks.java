/**
 * LeetCode 1665 — Minimum Initial Energy to Finish Tasks (Hard).
 * https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 8, 32 + 8000 случайных тестов n<=8 против перебора перестановок.
 *
 * ЧТО: tasks [actual,minimum]; старт требует >=minimum; тратится actual;
 * порядок любой; минимум начальной энергии.
 *
 * ПОЧЕМУ: E_required=max_i(prefixActual_i+minimum_i); обменный аргумент даёт
 * сортировку по (minimum-actual) по убыванию; проход ans=max(ans,spent+minimum),
 * spent+=actual; O(n log n).
 *
 * МИНИ-ПРИМЕР: [[1,2],[2,4],[4,8]] → 8; [[1,3],[2,4],[10,11],[10,12],[8,9]]
 * → 32.
 * Сложность: O(n log n) время, O(n) память на сортировку.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MinimumInitialEnergyToFinishTasks {

    public int minimumEffort(int[][] tasks) {
        Arrays.sort(tasks, (a, b) -> Integer.compare(b[1] - b[0], a[1] - a[0]));
        long ans = 0;
        long spent = 0;
        for (int[] t : tasks) {
            ans = Math.max(ans, spent + t[1]);
            spent += t[0];
        }
        return (int) ans;
    }
}
