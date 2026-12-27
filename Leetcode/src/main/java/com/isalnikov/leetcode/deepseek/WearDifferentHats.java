/**
 * LeetCode 1434 — Number of Ways to Wear Different Hats to Each Other (Hard).
 * https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1, 4, 24 + 6000 случайных тестов n<=5 против полного перебора.
 *
 * ЧТО: n<=10 человек, 40 шляп (1..40); hats[i] — предпочтения; число способов
 * раздать разные любимые шляпы mod 1e9+7.
 *
 * ПОЧЕМУ: DP по шляпам h=1..40, dp[mask] — обслуженные люди; ndp=dp.clone()
 * (шляпа никому) + отдать p из любителей h не в mask; переходы из старого dp;
 * ответ dp[(1<<n)-1]; O(40*2^n*n).
 *
 * МИНИ-ПРИМЕР: [[3,4],[4,5],[5]] → 1; [[3,5,1],[3,5]] → 4;
 * [[1,2,3,4]x4] → 24.
 * Сложность: O(40*2^n*n) время, O(2^n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.List;

public class WearDifferentHats {

    private static final int MOD = 1_000_000_007;

    /**
     * DP по шляпам с битмаской людей.
     */
    public int numberWays(List<List<Integer>> hats) {
        int n = hats.size();
        int[] peopleForHat = new int[41];
        for (int p = 0; p < n; p++) {
            for (int h : hats.get(p)) {
                peopleForHat[h] |= 1 << p;
            }
        }

        int states = 1 << n;
        int[] dp = new int[states];
        dp[0] = 1;

        for (int h = 1; h <= 40; h++) {
            int[] ndp = dp.clone();
            int people = peopleForHat[h];
            for (int mask = 0; mask < states; mask++) {
                int ways = dp[mask];
                if (ways == 0) continue;

                int available = people & ~mask;
                while (available != 0) {
                    int bit = available & -available;
                    int nextMask = mask | bit;
                    int value = ndp[nextMask] + ways;
                    if (value >= MOD) value -= MOD;
                    ndp[nextMask] = value;
                    available -= bit;
                }
            }
            dp = ndp;
        }

        return dp[states - 1];
    }
}
