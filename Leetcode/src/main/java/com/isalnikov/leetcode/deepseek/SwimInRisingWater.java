/**
 * LeetCode 778 — Swim in Rising Water (Hard).
 * https://leetcode.com/problems/swim-in-rising-water/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 16 + брутфорс 365 025 сеток (n=2,3 полностью + random n<=7) — OK.
 *
 * ЧТО: сетка n x n — перестановка 0..n^2-1. В момент t можно переходить
 * между 4-соседними клетками, если обе <= t. Минимальное t из (0,0) в (n-1,n-1).
 *
 * ПОЧЕМУ: время пути = максимум значений клеток на пути → minimax-путь.
 * Это Дейкстра с max() вместо сложения: dist[r][c] — минимальное время
 * достижения клетки; приоритетная очередь по (time,r,c); первое извлечение
 * цели даёт ответ. Устаревшие записи (time != dist) пропускаем.
 *
 * КАК: pq из (grid[0][0],0,0); relax newTime = max(time, grid[nr][nc]).
 *
 * МИНИ-ПРИМЕР: [[0,2],[1,3]]: (0)->(1,0) время 1 -> (1,1) время 3; (0,1)
 *   время 2; цель извлечена с time=3 → 3.
 * Сложность: O(n^2 log n) время, O(n^2) память; n<=50.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.PriorityQueue;

public class SwimInRisingWater {

    /**
     * Minimax-Дейкстра по сетке.
     */
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int[][] dist = new int[n][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        dist[0][0] = grid[0][0];
        pq.offer(new int[]{grid[0][0], 0, 0});

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int time = cur[0], r = cur[1], c = cur[2];

            if (time != dist[r][c]) {
                continue;
            }
            if (r == n - 1 && c == n - 1) {
                return time;
            }

            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr < 0 || nr >= n || nc < 0 || nc >= n) {
                    continue;
                }

                int newTime = Math.max(time, grid[nr][nc]);
                if (newTime < dist[nr][nc]) {
                    dist[nr][nc] = newTime;
                    pq.offer(new int[]{newTime, nr, nc});
                }
            }
        }

        return -1;
    }
}
