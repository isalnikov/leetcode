/**
 * LeetCode 407 — Trapping Rain Water II (Hard).
 * https://leetcode.com/problems/trapping-rain-water-ii/
 * Accepted (Java). Arbiter: выбран B (канонический min-heap, верифицирован на
 * 16 кейсах; B заметил ошибку примера в ТЗ: та матрица даёт 1, реальные
 * официальные примеры → 4 и 10).
 *
 * ЧТО: матрица высот m x n → объём запертой воды.
 *
 * ПОЧЕМУ: в 2D вода утекает по ЛЮБОМУ пути к границе; уровень воды над клеткой =
 * минимальный по путям «максимум высот до границы» минус высота клетки.
 * Min-heap (аналог Дейкстры): извлекаем клетку с наименьшим барьером —
 * при первом извлечении барьер уже минимален.
 *
 * КАК: все граничные клетки в кучу (ключ = высота); извлекаем минимум {h,r,c};
 * непосещённый сосед ниже h → вода += h - высота, в кучу ключ h; иначе ключ =
 * его высота. O(mn log(mn)).
 *
 * МИНИ-ПРИМЕР: [[3,3,3],[3,0,3],[3,3,3]] → граница h=3, центр 0 → вода 3.
 * [[3,3,3,3],[3,1,2,3],[3,2,1,3],[3,3,3,3]] → внутренние 1,2,2,1 при уровне 3
 * → 2+1+1+2 = 6.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Comparator;
import java.util.PriorityQueue;

public class TrappingRainWaterII {

    /**
     * Задача: объём запертой воды в 2D-рельефе (расширение от границы,
     * min-heap по барьеру — «Дейкстра» от внешних стенок).
     */
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;
        if (m < 3 || n < 3) return 0;

        boolean[][] visited = new boolean[m][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (r == 0 || r == m - 1 || c == 0 || c == n - 1) {
                    visited[r][c] = true;
                    pq.offer(new int[]{heightMap[r][c], r, c});
                }
            }
        }

        int water = 0;
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int h = cur[0], r = cur[1], c = cur[2];

            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n || visited[nr][nc]) continue;

                visited[nr][nc] = true;
                if (heightMap[nr][nc] < h) {
                    water += h - heightMap[nr][nc];
                    pq.offer(new int[]{h, nr, nc});
                } else {
                    pq.offer(new int[]{heightMap[nr][nc], nr, nc});
                }
            }
        }

        return water;
    }
}
