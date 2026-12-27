/**
 * LeetCode 312 — Burst Balloons (Hard).
 * https://leetcode.com/problems/burst-balloons/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BurstBalloons {

    /**
     * Задача: макс. монет за лопание всех шаров (nums[i-1]*nums[i]*nums[i+1], вне диапазона=1).
     *
     * Инсайт (interval DP): границы-единицы; dp[i][j] = макс за лопание строго между i,j;
     * k — ПОСЛЕДНИЙ лопнутый в (i,j): dp[i][k]+dp[k][j]+vals[i]*vals[k]*vals[j].
     *
     * Время O(n³), память O(n²).
     */
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] vals = new int[n + 2];
        vals[0] = 1; vals[n + 1] = 1;
        for (int i = 0; i < n; i++) vals[i + 1] = nums[i];
        int[][] dp = new int[n + 2][n + 2];
        for (int len = 2; len <= n + 1; len++) {
            for (int i = 0; i + len <= n + 1; i++) {
                int j = i + len;
                for (int k = i + 1; k < j; k++) {
                    dp[i][j] = Math.max(dp[i][j], dp[i][k] + dp[k][j] + vals[i] * vals[k] * vals[j]);
                }
            }
        }
        return dp[0][n + 1];
    }
}
