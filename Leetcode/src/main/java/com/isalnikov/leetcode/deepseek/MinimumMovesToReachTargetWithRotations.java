/**
 * LeetCode 1210 — Minimum Moves to Reach Target with Rotations (Hard).
 * https://leetcode.com/problems/minimum-moves-to-reach-target-with-rotations/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры + 5132 теста (исчерпывающе n=2,3 + 5000 случайных n<=7) против
 * независимого BFS по явным клеткам.
 *
 * ЧТО: змейка длины 2 на n x n (0 пусто, 1 стена); старт горизонтально
 * (0,0)-(0,1); цель горизонтально (n-1,n-2)-(n-1,n-1); ходы вправо/вниз/
 * поворот CW/CCW; минимум ходов или -1.
 *
 * ПОЧЕМУ: BFS по состояниям (r,c,dir): dir=0 горизонталь (r,c),(r,c+1),
 * dir=1 вертикаль (r,c),(r+1,c); проверки новых клеток; visited; O(n^2).
 *
 * МИНИ-ПРИМЕР: старт (0,0,0); цель (n-1,n-2,0); BFS по слоям находит минимум.
 * Сложность: O(n^2) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;

public class MinimumMovesToReachTargetWithRotations {

    /**
     * BFS по (r,c,dir) — верхняя/левая клетка + ориентация.
     */
    public int minimumMoves(int[][] grid) {
        int n = grid.length;
        boolean[][][] visited = new boolean[n][n][2];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0, 0});
        visited[0][0][0] = true;
        int moves = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] cur = queue.poll();
                int r = cur[0], c = cur[1], dir = cur[2];

                if (r == n - 1 && c == n - 2 && dir == 0) {
                    return moves;
                }

                if (dir == 0) {
                    if (c + 2 < n && grid[r][c + 2] == 0
                            && !visited[r][c + 1][0]) {
                        visited[r][c + 1][0] = true;
                        queue.offer(new int[]{r, c + 1, 0});
                    }
                    if (r + 1 < n && grid[r + 1][c] == 0
                            && grid[r + 1][c + 1] == 0) {
                        if (!visited[r + 1][c][0]) {
                            visited[r + 1][c][0] = true;
                            queue.offer(new int[]{r + 1, c, 0});
                        }
                        if (!visited[r][c][1]) {
                            visited[r][c][1] = true;
                            queue.offer(new int[]{r, c, 1});
                        }
                    }
                } else {
                    if (r + 2 < n && grid[r + 2][c] == 0
                            && !visited[r + 1][c][1]) {
                        visited[r + 1][c][1] = true;
                        queue.offer(new int[]{r + 1, c, 1});
                    }
                    if (c + 1 < n && grid[r][c + 1] == 0
                            && grid[r + 1][c + 1] == 0) {
                        if (!visited[r][c + 1][1]) {
                            visited[r][c + 1][1] = true;
                            queue.offer(new int[]{r, c + 1, 1});
                        }
                        if (!visited[r][c][0]) {
                            visited[r][c][0] = true;
                            queue.offer(new int[]{r, c, 0});
                        }
                    }
                }
            }
            moves++;
        }
        return -1;
    }
}
