/**
 * LeetCode 1278 — Palindrome Partitioning III (Hard).
 * https://leetcode.com/problems/palindrome-partitioning-iii/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 1, 0, 0 + 500 случайных строк n<=10 против перебора разбиений.
 *
 * ЧТО: разбить s (n<=100) на k непустых подотрезков; стоимость подотрезка —
 * минимум замен для палиндрома; минимизировать сумму.
 *
 * ПОЧЕМУ: cost[l][r]=(s[l]!=s[r])+cost[l+1][r-1]; dp[p][i] — минимум для
 * первых i символов на p частей: dp[p][i]=min_j dp[p-1][j]+cost[j][i-1];
 * база dp[0][0]=0; ответ dp[k][n]. O(k*n^2).
 *
 * МИНИ-ПРИМЕР: "abc", k=2: "ab"|"c"=1+0=1 → 1; "aabbc",3 → 0.
 * Сложность: O(k*n^2) время, O(n^2 + n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class PalindromePartitioningIII {

    /**
     * Предподсчёт cost + DP по числу частей и префиксам.
     */
    public int palindromePartition(String s, int k) {
        int n = s.length();
        int[][] cost = new int[n][n];
        for (int len = 2; len <= n; len++) {
            for (int l = 0; l + len - 1 < n; l++) {
                int r = l + len - 1;
                cost[l][r] = (s.charAt(l) == s.charAt(r) ? 0 : 1)
                        + (l + 1 <= r - 1 ? cost[l + 1][r - 1] : 0);
            }
        }

        final int INF = Integer.MAX_VALUE / 2;
        int[] prev = new int[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        for (int p = 1; p <= k; p++) {
            int[] cur = new int[n + 1];
            Arrays.fill(cur, INF);
            for (int i = p; i <= n; i++) {
                for (int j = p - 1; j <= i - 1; j++) {
                    if (prev[j] < INF) {
                        cur[i] = Math.min(cur[i], prev[j] + cost[j][i - 1]);
                    }
                }
            }
            prev = cur;
        }

        return prev[n];
    }
}
