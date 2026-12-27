/**
 * LeetCode 72 — Edit Distance (Hard).
 * https://leetcode.com/problems/edit-distance/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class EditDistance {

    /**
     * Задача: минимальное число операций (вставка/удаление/замена) для превращения
     * word1 в word2.
     *
     * Инсайт (ДП Левенштейна): dp[i][j] = dp[i-1][j-1] при равных символах, иначе
     * 1 + min(удаление dp[i-1][j], вставка dp[i][j-1], замена dp[i-1][j-1]).
     * 1D-прокрутка двух строк.
     *
     * Время O(m*n), память O(n).
     */
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        if (m == 0) return n;
        if (n == 0) return m;
        int[] prev = new int[n + 1], cur = new int[n + 1];
        for (int j = 0; j <= n; j++) prev[j] = j;
        for (int i = 1; i <= m; i++) {
            cur[0] = i;
            char c1 = word1.charAt(i - 1);
            for (int j = 1; j <= n; j++) {
                if (c1 == word2.charAt(j - 1)) cur[j] = prev[j - 1];
                else cur[j] = 1 + Math.min(prev[j], Math.min(cur[j - 1], prev[j - 1]));
            }
            int[] tmp = prev; prev = cur; cur = tmp;
        }
        return prev[n];
    }
}
