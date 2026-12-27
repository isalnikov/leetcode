/**
 * LeetCode 675 — Cut Off Trees for Golf Event (Hard).
 * https://leetcode.com/problems/cut-off-trees-for-golf-event/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * примеры 6, -1, 6; 50x50 стресс — 75 мс.
 *
 * ЧТО: сетка m x n (0 — блок, 1 — трава, >1 — дерево); старт (0,0); срубить
 * деревья по возрастанию высоты; сумма шагов (4 направления) или -1.
 *
 * ПОЧЕМУ: порядок фиксирован высотой → независимые BFS между соседними
 * деревьями; сумма расстояний; недостижимое дерево → -1.
 *
 * КАК: список деревьев [h,r,c], сортировка по h; BFS от cur по клеткам != 0.
 * O(T*m*n) время, O(m*n) память.
 *
 * МИНИ-ПРИМЕР [[1,2,3],[0,0,4],[7,6,5]]: деревья 2..7 по одному шагу → 6.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CutOffTreesForGolfEvent {

    /**
     * Задача: сумма шагов для срезания всех деревьев по возрастанию высоты.
     */
    public int cutOffTree(List<List<Integer>> forest) {
        int m = forest.size();
        int n = forest.get(0).size();

        List<int[]> trees = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int h = forest.get(r).get(c);
                if (h > 1) {
                    trees.add(new int[]{h, r, c});
                }
            }
        }

        trees.sort((a, b) -> Integer.compare(a[0], b[0]));

        int total = 0;
        int curR = 0, curC = 0;

        for (int[] tree : trees) {
            int dist = bfs(forest, m, n, curR, curC, tree[1], tree[2]);
            if (dist == -1) return -1;
            total += dist;
            curR = tree[1];
            curC = tree[2];
        }

        return total;
    }

    private int bfs(List<List<Integer>> forest, int m, int n,
                    int sr, int sc, int tr, int tc) {
        if (sr == tr && sc == tc) return 0;

        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, -1);

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        dist[sr][sc] = 0;
        queue.offer(new int[]{sr, sc});

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0], c = cell[1];

            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                if (dist[nr][nc] != -1 || forest.get(nr).get(nc) == 0) continue;

                dist[nr][nc] = dist[r][c] + 1;
                if (nr == tr && nc == tc) return dist[nr][nc];
                queue.offer(new int[]{nr, nc});
            }
        }

        return -1;
    }
}
