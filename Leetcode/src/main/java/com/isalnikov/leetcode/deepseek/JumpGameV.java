/**
 * LeetCode 1340 — Jump Game V (Hard).
 * https://leetcode.com/problems/jump-game-v/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 1, 7 + 25 000 случайных тестов n<=8 против полного DFS.
 *
 * ЧТО: arr n<=1000, d; прыжок i→j если |i-j|<=d, arr[i]>arr[j] и arr[i]>
 * всех arr[k] между; старт любой; максимум посещённых индексов.
 *
 * ПОЧЕМУ: прыжки только вниз → DAG; dp[i] с мемоизацией; при arr[j]>=arr[i]
 * break (стена блокирует всё дальше); dp=1+max; ответ max. O(n*d).
 *
 * МИНИ-ПРИМЕР: [6,4,14,6,8,13,9,7,10,6,12], d=2 → 4
 * (idx10(12)→idx8(10)→idx6(9)→idx7(7)); [3,3,3,3,3], d=3 → 1;
 * [7,6,5,4,3,2,1], d=1 → 7.
 * Сложность: O(n*d) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class JumpGameV {

    private int[] arr;
    private int d;
    private int[] dp;

    /**
     * Мемоизированный DFS по DAG прыжков вниз.
     */
    public int maxJumps(int[] arr, int d) {
        this.arr = arr;
        this.d = d;
        int n = arr.length;
        dp = new int[n];
        int ans = 1;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, dfs(i));
        }
        return ans;
    }

    private int dfs(int i) {
        if (dp[i] != 0) {
            return dp[i];
        }
        int best = 0;
        for (int j = i - 1; j >= Math.max(0, i - d); j--) {
            if (arr[j] >= arr[i]) {
                break;
            }
            best = Math.max(best, dfs(j));
        }
        for (int j = i + 1; j <= Math.min(arr.length - 1, i + d); j++) {
            if (arr[j] >= arr[i]) {
                break;
            }
            best = Math.max(best, dfs(j));
        }
        return dp[i] = 1 + best;
    }
}
