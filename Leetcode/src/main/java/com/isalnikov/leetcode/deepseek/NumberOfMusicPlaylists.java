/**
 * LeetCode 920 — Number of Music Playlists (Hard).
 * https://leetcode.com/problems/number-of-music-playlists/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 6, 6, 2 + 35 случаев полного перебора n^goal (n,goal<=5).
 *
 * ЧТО: n песен, плейлист длины goal; каждая песня хотя бы раз; повтор не
 * раньше чем через k других песен; число плейлистов mod 1e9+7.
 *
 * ПОЧЕМУ: dp[i][j] — число плейлистов длины i с j различными песнями;
 * dp[0][0]=1; последний трек новый: dp[i-1][j-1]*(n-(j-1)); повтор:
 * dp[i-1][j]*(j-k) при j>k; long для умножения; ответ dp[goal][n].
 *
 * МИНИ-ПРИМЕР: n=3, goal=3, k=1: dp[1][1]=3, dp[2][2]=6, dp[3][3]=6 → 6.
 *   n=2, goal=3, k=0: dp[3][2]=6 → 6.
 * Сложность: O(goal*n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

public class NumberOfMusicPlaylists {

    /**
     * DP по длине плейлиста и числу использованных песен.
     */
    public int numMusicPlaylists(int n, int goal, int k) {
        final long MOD = 1_000_000_007L;
        long[][] dp = new long[goal + 1][n + 1];
        dp[0][0] = 1L;
        for (int i = 1; i <= goal; i++) {
            for (int j = 1; j <= Math.min(i, n); j++) {
                long addNew = dp[i - 1][j - 1] * (n - (j - 1)) % MOD;
                long repeat = 0L;
                if (j > k) {
                    repeat = dp[i - 1][j] * (j - k) % MOD;
                }
                dp[i][j] = (addNew + repeat) % MOD;
            }
        }
        return (int) dp[goal][n];
    }
}
