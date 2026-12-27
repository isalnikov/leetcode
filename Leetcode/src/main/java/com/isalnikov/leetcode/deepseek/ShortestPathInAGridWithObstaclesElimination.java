/**
 * LeetCode 1293 — Shortest Path in a Grid with Obstacles Elimination (Hard).
 * https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, -1 + 3000/20000 случайных тестов против DFS/Dijkstra.
 *
 * ЧТО: сетка m x n<=40 (0 пусто, 1 препятствие); из (0,0) в (m-1,n-1),
 * сняв не более k препятствий; минимум шагов или -1.
 *
 * ПОЧЕМУ: BFS по (r,c,used): newUsed = used + grid[nr][nc] <= k;
 * visited[r][c][used] (k ограничиваем m+n-2); все рёбра веса 1 → уровневой
 * BFS даёт минимум; O(m*n*k).
 *
 * МИНИ-ПРИМЕР: [[0,0,0],[1,1,0],[0,0,0]], k=1 → 4 (путь вправо, вправо,
 * вниз, вниз); [[0,1,1],[1,1,1],[1,0,0]], k=1 → -1.
 * Сложность: O(m*n*k) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Queue;

public class ShortestPathInAGridWithObstaclesElimination {

    /**
     * Уровневой BFS по состояниям (r, c, used).
     */
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        int startUsed = grid[0][0];
        if (startUsed > k) {
            return -1;
        }
        if (m == 1 && n == 1) {
            return 0;
        }
        k = Math.min(k, m + n - 2);

        boolean[][][] visited = new boolean[m][n][k + 1];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0, startUsed});
        visited[0][0][startUsed] = true;

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int steps = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] cur = queue.poll();
                int r = cur[0];
                int c = cur[1];
                int used = cur[2];

                if (r == m - 1 && c == n - 1) {
                    return steps;
                }

                for (int[] d : dirs) {
                    int nr = r + d[0];
                    int nc = c + d[1];
                    if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                        continue;
                    }
                    int newUsed = used + grid[nr][nc];
                    if (newUsed > k || visited[nr][nc][newUsed]) {
                        continue;
                    }
                    visited[nr][nc][newUsed] = true;
                    queue.offer(new int[]{nr, nc, newUsed});
                }
            }
            steps++;
        }

        return -1;
    }
}
