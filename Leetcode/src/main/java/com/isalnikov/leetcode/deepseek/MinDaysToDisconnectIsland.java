/**
 * LeetCode 1568 — Minimum Number of Days to Disconnect Island (Hard).
 * https://leetcode.com/problems/minimum-number-of-days-to-disconnect-island/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2, 2, 0 + 10 000 случайных сеток m,n<=4 против перебора подмножеств.
 *
 * ЧТО: сетка m,n<=30; остров = 4-связная группа 1; связно при ровно одном
 * острове; за день 1→0; минимум дней до 0 или >=2 островов.
 *
 * ПОЧЕМУ: ответ 0/1/2; countIslands BFS; проверка удаления каждой 1; иначе 2
 * (лемма о северо-западной клетке суши с <=2 соседями); O((mn)^2).
 *
 * МИНИ-ПРИМЕР: [[0,1,1,0],[0,1,1,0],[0,0,0,0]] → 2; [[1,1]] → 2;
 * [[1,0],[0,1]] → 0.
 * Сложность: O((mn)^2) время, O(mn) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;

public class MinDaysToDisconnectIsland {

    /**
     * Проверка 0/1/2 с BFS-подсчётом островов.
     */
    public int minDays(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        if (countIslands(grid) != 1) {
            return 0;
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    grid[i][j] = 0;
                    if (countIslands(grid) != 1) {
                        return 1;
                    }
                    grid[i][j] = 1;
                }
            }
        }

        return 2;
    }

    private int countIslands(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        int islands = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && !seen[i][j]) {
                    islands++;
                    bfs(grid, seen, i, j);
                }
            }
        }

        return islands;
    }

    private void bfs(int[][] grid, boolean[][] seen, int startRow, int startCol) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        ArrayDeque<int[]> queue = new ArrayDeque<>();

        seen[startRow][startCol] = true;
        queue.offer(new int[]{startRow, startCol});

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];

            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n
                        && grid[nr][nc] == 1 && !seen[nr][nc]) {
                    seen[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
    }
}
