/**
 * LeetCode 887 — Super Egg Drop (Hard).
 * https://leetcode.com/problems/super-egg-drop/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2, 3, 4 + мемо-DP брутфорс (96 случаев) — 0 расхождений.
 *
 * ЧТО: k яиц, n этажей; минимальное число бросков в худшем случае для
 * определения критического этажа (0..n); разбитое яйцо исчезает.
 *
 * ПОЧЕМУ: инверсия задачи: f(e,m) — максимум этажей, различимых e яйцами
 * за m бросков: f(e,m) = f(e-1,m-1) + f(e,m-1) + 1. Ищем min m с f(k,m)>=n.
 * Массив dp[e] обновляем при e от k вниз: dp[e] += dp[e-1] + 1.
 *
 * МИНИ-ПРИМЕР: k=2, n=6: m=1 → [0,1,1]; m=2 → [0,2,3]; m=3 → [0,3,6] → 3.
 *   k=1, n=2 → 2.
 * Сложность: O(k * answer) время, O(k) память.
 */
package com.isalnikov.leetcode.deepseek;

public class SuperEggDrop {

    /**
     * Обратное DP по числу бросков и яиц.
     */
    public int superEggDrop(int k, int n) {
        int[] dp = new int[k + 1];
        for (int moves = 1; ; moves++) {
            for (int eggs = k; eggs >= 1; eggs--) {
                dp[eggs] += dp[eggs - 1] + 1;
            }
            if (dp[k] >= n) {
                return moves;
            }
        }
    }
}
