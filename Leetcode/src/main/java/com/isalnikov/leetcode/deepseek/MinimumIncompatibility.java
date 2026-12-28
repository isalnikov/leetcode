/**
 * LeetCode 1681 — Minimum Incompatibility (Hard).
 * https://leetcode.com/problems/minimum-incompatibility/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 6, -1 + 8000 случайных тестов n<=10 против полного перебора.
 *
 * ЧТО: n<=16, k подмножеств размера s=n/k, без равных внутри; стоимость =
 * max-min; минимизировать сумму; -1 если нельзя.
 *
 * ПОЧЕМУ: предвычисляем допустимые маски размера s с уникальными значениями
 * и стоимостью; dp[mask] — минимальная сумма для покрытия mask; берём
 * наименьший непокрытый бит i, перебираем допустимые группы cand с i;
 * dp[mask|cand] = min(dp[mask] + cost[cand]); ответ dp[full] или -1;
 * частота значения > k → -1.
 *
 * МИНИ-ПРИМЕР: [1,2,1,4], k=2 → 4; [6,3,8,1,3,1,2,2], k=4 → 6;
 * [5,3,3,6,3,3], k=3 → -1.
 * Сложность: O(3^n + n*2^n) время, O(2^n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MinimumIncompatibility {

    public int minimumIncompatibility(int[] nums, int k) {
        int n = nums.length;
        if (n % k != 0) return -1;
        int s = n / k;

        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : nums) {
            int c = freq.getOrDefault(x, 0) + 1;
            if (c > k) return -1;
            freq.put(x, c);
        }

        int full = (1 << n) - 1;
        long[] cost = new long[1 << n];
        Arrays.fill(cost, -1);

        for (int mask = 0; mask <= full; mask++) {
            if (Integer.bitCount(mask) != s) continue;
            Set<Integer> seen = new HashSet<>();
            int mn = Integer.MAX_VALUE;
            int mx = Integer.MIN_VALUE;
            boolean ok = true;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    int v = nums[i];
                    if (!seen.add(v)) {
                        ok = false;
                        break;
                    }
                    mn = Math.min(mn, v);
                    mx = Math.max(mx, v);
                }
            }
            if (ok) cost[mask] = (long) mx - mn;
        }

        final long INF = Long.MAX_VALUE / 4;
        long[] dp = new long[1 << n];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int mask = 0; mask <= full; mask++) {
            if (dp[mask] == INF || mask == full) continue;
            int rem = full ^ mask;
            int iBit = rem & -rem;
            int rest = rem ^ iBit;
            for (int sub = rest; ; sub = (sub - 1) & rest) {
                int cand = sub | iBit;
                if (Integer.bitCount(cand) == s && cost[cand] >= 0) {
                    int next = mask | cand;
                    long nd = dp[mask] + cost[cand];
                    if (nd < dp[next]) dp[next] = nd;
                }
                if (sub == 0) break;
            }
        }

        return dp[full] == INF ? -1 : (int) dp[full];
    }
}
