/**
 * LeetCode 1494 — Parallel Courses II (Hard).
 * https://leetcode.com/problems/parallel-courses-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 4 + 10 000 случайных DAG n<=8 против BFS.
 *
 * ЧТО: n<=15 курсов, DAG-пререквизиты, <=k курсов за семестр; минимум семестров.
 *
 * ПОЧЕМУ: битмаска пройденных курсов; pre[i]; avail — курсы с pre[i] ⊆ mask;
 * если avail<=k берём всех, иначе подмаски размера k; dp[mask|take]=dp[mask]+1;
 * ответ dp[full-1]; O(3^n).
 *
 * МИНИ-ПРИМЕР: [[2,1],[3,1],[1,4]], k=2 → 3 ({2,3},{1},{4});
 * [[2,1],[3,1],[4,1],[1,5]], k=2 → 4.
 * Сложность: O(3^n) время, O(2^n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class ParallelCoursesII {

    /**
     * DP по битмаскам пройденных курсов.
     */
    public int minNumberOfSemesters(int n, int[][] relations, int k) {
        int[] pre = new int[n];
        for (int[] r : relations) {
            pre[r[1] - 1] |= 1 << (r[0] - 1);
        }

        int total = 1 << n;
        int full = total - 1;
        int inf = n + 1;
        int[] dp = new int[total];
        Arrays.fill(dp, inf);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == inf) {
                continue;
            }

            int avail = 0;
            for (int i = 0; i < n; i++) {
                int bit = 1 << i;
                if ((mask & bit) == 0 && (pre[i] & mask) == pre[i]) {
                    avail |= bit;
                }
            }

            if (avail == 0) {
                continue;
            }

            if (Integer.bitCount(avail) <= k) {
                int next = mask | avail;
                dp[next] = Math.min(dp[next], dp[mask] + 1);
            } else {
                for (int sub = avail; sub > 0; sub = (sub - 1) & avail) {
                    if (Integer.bitCount(sub) == k) {
                        int next = mask | sub;
                        dp[next] = Math.min(dp[next], dp[mask] + 1);
                    }
                }
            }
        }

        return dp[full];
    }
}
