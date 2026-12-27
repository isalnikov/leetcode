/**
 * LeetCode 1595 — Minimum Cost to Connect Two Groups of Points (Hard).
 * https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 17, 4 + 6000 случайных тестов size1*size2<=16 против перебора рёбер.
 *
 * ЧТО: cost n1 x n2 (n1>=n2<=12); каждое ребро соединяет группы; каждая
 * вершина обеих групп должна иметь >=1 связь; минимум стоимости.
 *
 * ПОЧЕМУ: для каждой строки выбираем одно основное ребро j; dp[mask] — min
 * стоимость, mask — покрытые столбцы; непокрытые столбцы добираем minCol[j]
 * (доказательство в обе стороны); O(n1*n2*2^n2).
 *
 * МИНИ-ПРИМЕР: [[15,96],[36,2]] → 17 (15+2); [[1,3,5],[4,1,1],[1,5,3]] → 4.
 * Сложность: O(n1*n2*2^n2) время, O(2^n2) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.List;

public class ConnectTwoGroupsMinCost {

    /**
     * DP по маске покрытых точек второй группы + minCol для непокрытых.
     */
    public int connectTwoGroups(List<List<Integer>> cost) {
        int n1 = cost.size();
        int n2 = cost.get(0).size();
        int[] minCol = new int[n2];
        for (int j = 0; j < n2; j++) {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < n1; i++) {
                best = Math.min(best, cost.get(i).get(j));
            }
            minCol[j] = best;
        }

        int totalMasks = 1 << n2;
        final int INF = 1_000_000_000;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int i = 0; i < n1; i++) {
            int[] ndp = new int[totalMasks];
            Arrays.fill(ndp, INF);
            for (int mask = 0; mask < totalMasks; mask++) {
                if (dp[mask] == INF) continue;
                for (int j = 0; j < n2; j++) {
                    int nextMask = mask | (1 << j);
                    int candidate = dp[mask] + cost.get(i).get(j);
                    if (candidate < ndp[nextMask]) {
                        ndp[nextMask] = candidate;
                    }
                }
            }
            dp = ndp;
        }

        int answer = INF;
        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == INF) continue;
            int total = dp[mask];
            for (int j = 0; j < n2; j++) {
                if ((mask & (1 << j)) == 0) {
                    total += minCol[j];
                }
            }
            answer = Math.min(answer, total);
        }
        return answer;
    }
}
