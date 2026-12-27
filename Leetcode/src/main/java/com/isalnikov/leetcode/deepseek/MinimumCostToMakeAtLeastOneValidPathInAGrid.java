/**
 * LeetCode 1368 — Minimum Cost to Make at Least One Valid Path in a Grid (Hard).
 * https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * фактические примеры 2, 1, 1 + 5000+ случайных сеток против Dijkstra/Bellman-Ford.
 *
 * ЧТО: сетка m x n<=100 со стрелками 1→вправо, 2→влево, 3→вниз, 4→вверх;
 * старт (0,0), цель (m-1,n-1); по стрелке 0, смена стрелки 1; минимум изменений.
 *
 * ПОЧЕМУ: рёбра веса 0/1; 0-1 BFS на ArrayDeque (0 → addFirst, 1 → addLast);
 * dist[m][n]; O(m*n).
 *
 * МИНИ-ПРИМЕР: [[1,1,1,1],[2,2,2,2],[3,3,3,3],[4,4,4,4]] → 2;
 * [[1,1,3],[3,2,2],[1,3,4]] → 1; [[1,2],[4,3]] → 1.
 * Сложность: O(m*n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MinimumCostToMakeAtLeastOneValidPathInAGrid {

    /**
     * 0-1 BFS по клеткам.
     */
    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dr = {0, 0, 0, 1, -1};
        int[] dc = {0, 1, -1, 0, 0};
        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[0][0] = 0;
        Deque<int[]> dq = new ArrayDeque<>();
        dq.addFirst(new int[]{0, 0});
        while (!dq.isEmpty()) {
            int[] cur = dq.pollFirst();
            int r = cur[0], c = cur[1];
            int d = dist[r][c];
            for (int k = 1; k <= 4; k++) {
                int nr = r + dr[k], nc = c + dc[k];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                int w = (k == grid[r][c]) ? 0 : 1;
                if (dist[nr][nc] > d + w) {
                    dist[nr][nc] = d + w;
                    if (w == 0) dq.addFirst(new int[]{nr, nc});
                    else dq.addLast(new int[]{nr, nc});
                }
            }
        }
        return dist[m - 1][n - 1];
    }
}
