/**
 * LeetCode 120 — Triangle (Medium).
 * https://leetcode.com/problems/triangle/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.List;

public class Triangle {

    /**
     * Задача: минимальная сумма пути сверху вниз (шаг из (i,j) в (i+1,j) или (i+1,j+1)).
     *
     * Инсайт (bottom-up ДП): один массив размером с нижний ряд; снизу вверх
     * dp[j] = min(dp[j], dp[j+1]) + value; ответ — dp[0].
     *
     * Время O(n^2), память O(n).
     */
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n];
        List<Integer> last = triangle.get(n - 1);
        for (int j = 0; j < n; j++) dp[j] = last.get(j);
        for (int i = n - 2; i >= 0; i--) {
            List<Integer> row = triangle.get(i);
            for (int j = 0; j <= i; j++) dp[j] = Math.min(dp[j], dp[j + 1]) + row.get(j);
        }
        return dp[0];
    }
}
