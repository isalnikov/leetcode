/**
 * LeetCode 1223 — Dice Roll Simulation (Hard).
 * https://leetcode.com/problems/dice-roll-simulation/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 34, 30, 181 + 1104 сравнения с перебором 6^n при n<=6,
 * стресс n=5000 (~8 мс).
 *
 * ЧТО: кубик 6 граней, rollMax[i] — максимум подряд идущих i+1; число
 * последовательностей длины n mod 1e9+7.
 *
 * ПОЧЕМУ: dp[f][k] — число последовательностей текущей длины, кончающихся
 * гранью f ровно k раз подряд; same-face → k+1 если k<rollMax[f];
 * другая грань f ← total - sumF[f] в ndp[f][1]. O(n*6*15).
 *
 * МИНИ-ПРИМЕР: n=2, [1,1,1,1,1,1] → 6*5=30; [1,1,2,2,2,3] → 30+4=34.
 * Сложность: O(n*6*15) время, O(6*16) память.
 */
package com.isalnikov.leetcode.deepseek;

public class DiceRollSimulation {

    /**
     * DP по последней грани и длине серии.
     */
    public int dieSimulator(int n, int[] rollMax) {
        final int MOD = 1_000_000_007;
        int[][] dp = new int[6][16];
        for (int f = 0; f < 6; f++) dp[f][1] = 1;
        for (int len = 2; len <= n; len++) {
            int total = 0;
            int[] sumF = new int[6];
            for (int f = 0; f < 6; f++) {
                for (int k = 1; k <= rollMax[f]; k++) {
                    sumF[f] += dp[f][k];
                    if (sumF[f] >= MOD) sumF[f] -= MOD;
                }
                total += sumF[f];
                if (total >= MOD) total -= MOD;
            }
            int[][] ndp = new int[6][16];
            for (int f = 0; f < 6; f++) {
                for (int k = 1; k < rollMax[f]; k++) {
                    ndp[f][k + 1] = dp[f][k];
                }
                ndp[f][1] = total - sumF[f];
                if (ndp[f][1] < 0) ndp[f][1] += MOD;
            }
            dp = ndp;
        }
        int ans = 0;
        for (int f = 0; f < 6; f++) {
            for (int k = 1; k <= rollMax[f]; k++) {
                ans += dp[f][k];
                if (ans >= MOD) ans -= MOD;
            }
        }
        return ans;
    }
}
