/**
 * LeetCode 1659 — Maximize Grid Happiness (Hard).
 * https://leetcode.com/problems/maximize-grid-happiness/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 240, 260 + 6000 случайных малых случаев против полного перебора 3^(m*n).
 *
 * ЧТО: m x n<=5; I интровертов, E экстравертов; можно не всех и пустые клетки;
 * интроверт 120 -30 за соседа; экстраверт 40 +20 за соседа; максимум счастья.
 *
 * ПОЧЕМУ: профильная DP по строкам с троичными масками (0/1/2), S=3^n<=243;
 * пары I-I=-60, I-E=-10, E-E=+40; rowBase/vertScore; dp[prev][i][e];
 * O(m*3^(2n)*I*E).
 *
 * МИНИ-ПРИМЕР: m=2,n=3,I=1,E=2 → 240; m=3,n=1,I=2,E=1 → 260.
 * Сложность: O(m*3^(2n)*(I+1)*(E+1)) время, O(3^n*I*E) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MaximizeGridHappiness {

    public int getMaxGridHappiness(int m, int n, int introvertsCount, int extrovertsCount) {
        int S = 1;
        for (int k = 0; k < n; k++) S *= 3;

        int[] cntI = new int[S];
        int[] cntE = new int[S];
        int[] rowBase = new int[S];

        for (int mask = 0; mask < S; mask++) {
            int x = mask;
            int prev = 0;
            int base = 0;
            int ci = 0;
            int ce = 0;
            for (int c = 0; c < n; c++) {
                int cur = x % 3;
                x /= 3;
                if (cur == 1) {
                    ci++;
                    base += 120;
                } else if (cur == 2) {
                    ce++;
                    base += 40;
                }
                if (c > 0) base += pairScore(prev, cur);
                prev = cur;
            }
            cntI[mask] = ci;
            cntE[mask] = ce;
            rowBase[mask] = base;
        }

        int[][] vert = new int[S][S];
        for (int a = 0; a < S; a++) {
            for (int b = 0; b < S; b++) {
                int x = a;
                int y = b;
                int sum = 0;
                for (int c = 0; c < n; c++) {
                    sum += pairScore(x % 3, y % 3);
                    x /= 3;
                    y /= 3;
                }
                vert[a][b] = sum;
            }
        }

        int I = introvertsCount;
        int E = extrovertsCount;
        int strideE = E + 1;
        int strideI = I + 1;
        int perMask = strideI * strideE;
        int totalStates = S * perMask;
        final int NEG = -1_000_000_000;

        int[] dp = new int[totalStates];
        Arrays.fill(dp, NEG);
        dp[0] = 0;

        for (int r = 0; r < m; r++) {
            int[] ndp = new int[totalStates];
            Arrays.fill(ndp, NEG);
            for (int prev = 0; prev < S; prev++) {
                int prevOff = prev * perMask;
                int[] vvert = vert[prev];
                for (int i = 0; i <= I; i++) {
                    int oldOff = prevOff + i * strideE;
                    for (int e = 0; e <= E; e++) {
                        int old = dp[oldOff + e];
                        if (old == NEG) continue;
                        for (int cur = 0; cur < S; cur++) {
                            int ni = i + cntI[cur];
                            int ne = e + cntE[cur];
                            if (ni > I || ne > E) continue;
                            int pos = cur * perMask + ni * strideE + ne;
                            int cand = old + rowBase[cur] + vvert[cur];
                            if (cand > ndp[pos]) ndp[pos] = cand;
                        }
                    }
                }
            }
            dp = ndp;
        }

        int ans = 0;
        for (int val : dp) {
            if (val > ans) ans = val;
        }
        return ans;
    }

    private int pairScore(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (a == 1 && b == 1) return -60;
        if (a == 2 && b == 2) return 40;
        return -10;
    }
}
