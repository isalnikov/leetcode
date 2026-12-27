/**
 * LeetCode 1411 — Number of Ways to Paint N × 3 Grid (Hard).
 * https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * n=1..5 против полного перебора раскрасок (12,54,246,1122,5118), n=5000 → 30228214.
 *
 * ЧТО: n x 3 сетка, 3 цвета; соседние по стороне клетки разных цветов;
 * число раскрасок mod 1e9+7; n<=5000.
 *
 * ПОЧЕМУ: строки двух типов A=ABA (6) и B=ABC (6); переходы из A → 3A+2B,
 * из B → 2A+2B; dpA=dpB=6; newA=3*dpA+2*dpB, newB=2*dpA+2*dpB; ответ
 * dpA+dpB; O(n), O(1).
 *
 * МИНИ-ПРИМЕР: n=1: 12; n=2: 54; n=3: 246; n=5000: 30228214.
 * Сложность: O(n) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class NumberOfWaysToPaintN3Grid {

    /**
     * Двухсостояточная ДП по типам строк.
     */
    public int numOfWays(int n) {
        final long MOD = 1_000_000_007L;
        long a = 6;
        long b = 6;

        for (int i = 2; i <= n; i++) {
            long nextA = (3 * a + 2 * b) % MOD;
            long nextB = (2 * a + 2 * b) % MOD;
            a = nextA;
            b = nextB;
        }
        return (int) ((a + b) % MOD);
    }
}
