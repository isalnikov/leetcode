/**
 * LeetCode 960 — Delete Columns to Make Sorted III (Hard).
 * https://leetcode.com/problems/delete-columns-to-make-sorted-iii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 4, 0 + 20 000 случайных тестов n,m<=8 против 2^m-брутфорса.
 *
 * ЧТО: strs n x m (<=100); удалить минимум столбцов, чтобы каждая строка
 * стала лексикографически неубывающей.
 *
 * ПОЧЕМУ: оставить максимум столбцов; совместимость соседних i<j: для всех
 * строк strs[r][i] <= strs[r][j]; LIS по столбцам: dp[j] = max(dp[i]+1)
 * по совместимым i<j; ответ m - max(dp).
 *
 * МИНИ-ПРИМЕР: ["babca","bbazb"]: совместимы 0→3, 1→3, 1→4, 2→3; LIS=2
 *   (столбцы 1 и 3) → 5-2=3. ["edcba"]: LIS=1 → 4. ["ghi","def","abc"] → 0.
 * Сложность: O(m^2 * n) время, O(m) память.
 */
package com.isalnikov.leetcode.deepseek;

public class DeleteColumnsToMakeSortedIII {

    /**
     * LIS по столбцам с проверкой совместимости во всех строках.
     */
    public int minDeletionSize(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();
        int[] dp = new int[m];
        int best = 0;

        for (int j = 0; j < m; j++) {
            dp[j] = 1;
            for (int i = 0; i < j; i++) {
                boolean ok = true;
                for (int r = 0; r < n; r++) {
                    if (strs[r].charAt(i) > strs[r].charAt(j)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    dp[j] = Math.max(dp[j], dp[i] + 1);
                }
            }
            best = Math.max(best, dp[j]);
        }

        return m - best;
    }
}
