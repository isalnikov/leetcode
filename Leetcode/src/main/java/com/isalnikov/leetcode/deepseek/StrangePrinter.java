/**
 * LeetCode 664 — Strange Printer (Hard).
 * https://leetcode.com/problems/strange-printer/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * BFS brute-force 13000 random + все строки n<=6 — 0 расхождений.
 *
 * ЧТО: печать одного символа по любому интервалу за ход (перезапись);
 * минимум ходов для s.
 *
 * ПОЧЕМУ: интервальный DP dp[i][j]: либо s[i] отдельным ходом (dp[i+1][j]+1),
 * либо «присоединить» s[i] к s[k] (s[k]==s[i]): dp[i+1][k-1] + dp[k][j]
 * (ход для s[k] растягивается на позицию i через перезапись).
 *
 * КАК: dp[i][i]=1; len=2..n; for k: if s[k]==s[i] → min. O(n^3), O(n^2).
 *
 * МИНИ-ПРИМЕР: "aba" → 2; "abc" → 3; "aaabbb" → 2.
 */
package com.isalnikov.leetcode.deepseek;

public class StrangePrinter {

    /**
     * Задача: минимум ходов странного принтера (перезапись по интервалу).
     */
    public int strangePrinter(String s) {
        int n = s.length();
        if (n == 0) return 0;
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                dp[i][j] = dp[i + 1][j] + 1;
                for (int k = i + 1; k <= j; k++) {
                    if (s.charAt(k) == s.charAt(i)) {
                        int middle = (k == i + 1) ? 0 : dp[i + 1][k - 1];
                        dp[i][j] = Math.min(dp[i][j], middle + dp[k][j]);
                    }
                }
            }
        }
        return dp[0][n - 1];
    }
}
