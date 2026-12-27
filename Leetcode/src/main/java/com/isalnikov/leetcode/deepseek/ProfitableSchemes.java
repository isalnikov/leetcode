/**
 * LeetCode 879 — Profitable Schemes (Hard).
 * https://leetcode.com/problems/profitable-schemes/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2 и 7 + 1000 случайных тестов k<=15 против перебора 2^k.
 *
 * ЧТО: n участников; crime i требует group[i] и даёт profit[i]; схема —
 * подмножество с суммой group <= n и profit >= minProfit; вернуть число
 * схем mod 1e9+7.
 *
 * ПОЧЕМУ: dp[m][p] — число способов занять m участников с прибылью
 * p = min(minProfit, actual) (прибыль выше minProfit неразличима).
 * 0/1 переходы: для crime (g,pr), m сверху вниз (n-g..0), p 0..minProfit:
 * dp[m+g][min(minProfit,p+pr)] += dp[m][p]. Ответ = sum_m dp[m][minProfit].
 *
 * МИНИ-ПРИМЕР: n=5, minProfit=3, group=[2,2], profit=[2,3]: dp[2][2]=1;
 *   затем dp[2][3]+=1, dp[4][3]+=1 → ответ 2.
 * Сложность: O(crimes * n * minProfit), память O(n * minProfit).
 */
package com.isalnikov.leetcode.deepseek;

public class ProfitableSchemes {

    /**
     * 0/1 DP по числу участников и обрезанной прибыли.
     */
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        final int MOD = 1_000_000_007;
        int[][] dp = new int[n + 1][minProfit + 1];
        dp[0][0] = 1;

        for (int i = 0; i < group.length; i++) {
            int g = group[i];
            int pr = profit[i];
            if (g > n) continue;

            for (int m = n - g; m >= 0; m--) {
                for (int p = 0; p <= minProfit; p++) {
                    int cur = dp[m][p];
                    if (cur == 0) continue;
                    int np = Math.min(minProfit, p + pr);
                    dp[m + g][np] = (dp[m + g][np] + cur) % MOD;
                }
            }
        }

        int ans = 0;
        for (int m = 0; m <= n; m++) {
            ans += dp[m][minProfit];
            if (ans >= MOD) ans -= MOD;
        }
        return ans;
    }
}
