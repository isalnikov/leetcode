/**
 * LeetCode 375 — Guess Number Higher or Lower II (Medium).
 * https://leetcode.com/problems/guess-number-higher-or-lower-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class GuessNumberHigherOrLowerII {

    /**
     * Задача: мин. гарантированная стоимость угадывания числа 1..n
     * (цена догадки x = x; ответ "Higher"/"Lower" — худший случай).
     *
     * Инсайт (интервальная DP): f(i,j) = min_x { x + max(f(i,x-1), f(x+1,j)) };
     * i>=j → 0.
     *
     * Время O(n^2) состояний (формально O(n^3)), память O(n^2).
     */
    public int getMoneyAmount(int n) {
        int[][] memo = new int[n + 2][n + 2];
        for (int[] row : memo) Arrays.fill(row, -1);
        return guess(1, n, memo);
    }

    private int guess(int i, int j, int[][] memo) {
        if (i >= j) return 0;
        if (memo[i][j] != -1) return memo[i][j];
        int cost = Integer.MAX_VALUE;
        for (int x = i; x <= j; x++) {
            int c = x + Math.max(guess(i, x - 1, memo), guess(x + 1, j, memo));
            cost = Math.min(cost, c);
        }
        memo[i][j] = cost;
        return cost;
    }
}
