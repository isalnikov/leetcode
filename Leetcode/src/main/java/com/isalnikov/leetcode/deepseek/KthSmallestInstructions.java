/**
 * LeetCode 1643 — Kth Smallest Instructions (Hard).
 * https://leetcode.com/problems/kth-smallest-instructions/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры HHHVV, HHVHV, VHH + полный перебор всех строк row,col<=7.
 *
 * ЧТО: destination=[row,col]; H вправо, V вниз; k-я лексикографически наименьшая
 * строка (H<V), 1-индексация.
 *
 * ПОЧЕМУ: блок строк с H раньше V; waysH=C(h-1+v,h-1); если k<=waysH → H,
 * иначе k-=waysH → V; биномы по Паскалю long; O(row+col).
 *
 * МИНИ-ПРИМЕР: [2,3], k=1 → HHHVV; k=2 → HHVHV; [1,2], k=3 → VHH.
 * Сложность: O(row+col) время, O((row+col)^2) память.
 */
package com.isalnikov.leetcode.deepseek;

public class KthSmallestInstructions {

    public String kthSmallestPath(int[] destination, int k) {
        int v = destination[0];
        int h = destination[1];
        int total = h + v;

        long[][] c = new long[total + 1][total + 1];
        for (int n = 0; n <= total; n++) {
            c[n][0] = 1L;
            c[n][n] = 1L;
            for (int r = 1; r < n; r++) {
                c[n][r] = c[n - 1][r - 1] + c[n - 1][r];
            }
        }

        StringBuilder ans = new StringBuilder(total);
        while (h > 0 || v > 0) {
            if (h == 0) {
                ans.append('V');
                v--;
            } else if (v == 0) {
                ans.append('H');
                h--;
            } else {
                long waysH = c[h - 1 + v][h - 1];
                if (k <= waysH) {
                    ans.append('H');
                    h--;
                } else {
                    k -= waysH;
                    ans.append('V');
                    v--;
                }
            }
        }
        return ans.toString();
    }
}
