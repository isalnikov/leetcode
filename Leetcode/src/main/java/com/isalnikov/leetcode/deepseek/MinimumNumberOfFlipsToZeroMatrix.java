/**
 * LeetCode 1284 — Minimum Number of Flips to Convert Binary Matrix to Zero Matrix (Hard).
 * https://leetcode.com/problems/minimum-number-of-flips-to-convert-binary-matrix-to-zero-matrix/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 0 + все состояния 1x1..3x3 (606 штук) против полного перебора.
 *
 * ЧТО: матрица m,n<=3; ход — переворот клетки и 4 соседей; минимум ходов
 * до нулей или -1.
 *
 * ПОЧЕМУ: состояний 2^(mn)<=512; битмаска; ход = XOR с flipMask[r][c];
 * BFS по графу состояний (рёбра веса 1); dist[]; если 0 недостижим — -1.
 *
 * МИНИ-ПРИМЕР: [[0,0],[0,1]] → 3; [[0]] → 0.
 * Сложность: O(2^(mn)*mn) время, O(2^(mn)) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class MinimumNumberOfFlipsToZeroMatrix {

    /**
     * BFS по битмаскам состояний.
     */
    public int minFlips(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int total = m * n;

        int start = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 1) {
                    start |= 1 << (r * n + c);
                }
            }
        }

        int[][] flipMask = new int[m][n];
        int[] dr = {-1, 1, 0, 0, 0};
        int[] dc = {0, 0, -1, 1, 0};
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int mask = 0;
                for (int d = 0; d < 5; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                        mask |= 1 << (nr * n + nc);
                    }
                }
                flipMask[r][c] = mask;
            }
        }

        int size = 1 << total;
        int[] dist = new int[size];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new ArrayDeque<>();
        dist[start] = 0;
        q.offer(start);

        while (!q.isEmpty()) {
            int cur = q.poll();
            if (cur == 0) {
                return dist[cur];
            }
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    int next = cur ^ flipMask[r][c];
                    if (dist[next] == -1) {
                        dist[next] = dist[cur] + 1;
                        q.offer(next);
                    }
                }
            }
        }
        return -1;
    }
}
