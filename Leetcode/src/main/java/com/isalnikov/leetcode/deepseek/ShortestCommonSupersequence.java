/**
 * LeetCode 1092 — Shortest Common Supersequence (Hard).
 * https://leetcode.com/problems/shortest-common-supersequence/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры "cabac", "aaaaaaaa" + 2000 случайных пар (длина/подпоследовательности).
 *
 * ЧТО: кратчайшая строка, содержащая str1 и str2 как подпоследовательности
 * (любая кратчайшая); длины <= 1000.
 *
 * ПОЧЕМУ: SCS через LCS: |SCS| = |str1|+|str2|-|LCS|; dp[i][j] — LCS суффиксов;
 * восстановление: равные символы берём один раз (i++,j++), иначе символ из
 * str1 при dp[i+1][j] >= dp[i][j+1] (i++), иначе из str2 (j++); остатки в конец.
 *
 * МИНИ-ПРИМЕР: "abac","cab": LCS="ab" → длина 5 → "cabac".
 *   "aaaaaaaa","aaaaaaaa" → "aaaaaaaa".
 * Сложность: O(m*n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

public class ShortestCommonSupersequence {

    /**
     * LCS DP (суффиксы) + восстановление SCS.
     */
    public String shortestCommonSupersequence(String str1, String str2) {
        int m = str1.length(), n = str2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (str1.charAt(i) == str2.charAt(j)) {
                    dp[i][j] = dp[i + 1][j + 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = 0, j = 0;
        while (i < m && j < n) {
            if (str1.charAt(i) == str2.charAt(j)) {
                sb.append(str1.charAt(i));
                i++;
                j++;
            } else if (dp[i + 1][j] >= dp[i][j + 1]) {
                sb.append(str1.charAt(i));
                i++;
            } else {
                sb.append(str2.charAt(j));
                j++;
            }
        }
        while (i < m) sb.append(str1.charAt(i++));
        while (j < n) sb.append(str2.charAt(j++));
        return sb.toString();
    }
}
