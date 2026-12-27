/**
 * LeetCode 1575 — Count All Possible Routes (Hard).
 * https://leetcode.com/problems/count-all-possible-routes/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 5, 0 + 6000 случайных тестов n<=5, fuel<=10 против перебора.
 *
 * ЧТО: города на прямой; старт start, финиш finish, топливо fuel<=200;
 * переход i→j стоит |loc[i]-loc[j]|; можно повторять города; число маршрутов
 * start→finish с расходом <= fuel mod 1e9+7.
 *
 * ПОЧЕМУ: каждый приход в finish — маршрут (+1), но путь можно продолжить;
 * состояние (cur, rem); dp(cur,rem)=[cur==finish]+sum dp(next, rem-cost);
 * мемоизация; O(n^2*fuel).
 *
 * МИНИ-ПРИМЕР: [2,3,6,8,4], 1, 3, 5 → 4; [4,3,1], 1, 0, 6 → 5;
 * [5,2,1], 0, 2, 3 → 0.
 * Сложность: O(n^2*fuel) время, O(n*fuel) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class CountAllPossibleRoutes {

    private static final long MOD = 1_000_000_007L;
    private int[] loc;
    private int finish;
    private long[][] memo;

    private long dfs(int cur, int rem) {
        long[] row = memo[cur];
        if (row[rem] != -1L) return row[rem];
        long ways = (cur == finish) ? 1L : 0L;
        for (int next = 0; next < loc.length; next++) {
            if (next == cur) continue;
            int cost = Math.abs(loc[cur] - loc[next]);
            if (cost <= rem) {
                ways += dfs(next, rem - cost);
                if (ways >= MOD) ways -= MOD;
            }
        }
        row[rem] = ways;
        return ways;
    }

    /**
     * Мемоизированный DFS по (город, остаток топлива).
     */
    public int countRoutes(int[] locations, int start, int finish, int fuel) {
        this.loc = locations;
        this.finish = finish;
        this.memo = new long[locations.length][fuel + 1];
        for (long[] row : memo) Arrays.fill(row, -1L);
        return (int) dfs(start, fuel);
    }
}
