/**
 * LeetCode 390 — Elimination Game (Hard).
 * https://leetcode.com/problems/elimination-game/
 * Accepted (Java). Arbiter: оба корректны (сверено с brute-force); выбран B.
 */
package com.isalnikov.leetcode.deepseek;

public class EliminationGame {

    /**
     * Задача: последнее выжившее при чередующемся вычёркивании каждого второго.
     *
     * Инсайт (математика O(log n)): прогрессия head/step; голова сдвигается,
     * если направление слева ИЛИ remaining нечётно; step *=2, remaining /=2.
     *
     * Время O(log n), память O(1).
     */
    public int lastRemaining(int n) {
        int head = 1;
        int step = 1;
        boolean left = true;
        int remaining = n;
        while (remaining > 1) {
            if (left || remaining % 2 == 1) {
                head += step;
            }
            remaining /= 2;
            step *= 2;
            left = !left;
        }
        return head;
    }
}
