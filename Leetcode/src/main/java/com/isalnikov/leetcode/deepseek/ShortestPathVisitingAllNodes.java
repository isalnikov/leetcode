/**
 * LeetCode 847 — Shortest Path Visiting All Nodes (Hard).
 * https://leetcode.com/problems/shortest-path-visiting-all-nodes/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример 1 (реальный официальный: [[1,2,3],[0],[0],[0]] → 4), пример 2 → 4
 * + 1800 случайных графов n<=6 против перебора перестановок.
 *
 * ЧТО: связный неориентированный граф n<=12 (списки смежности); минимум
 * рёбер в маршруте, посещающем все вершины (старт/финиш любые, повторы можно).
 *
 * ПОЧЕМУ: BFS по состояниям (mask, u): маска посещённых + текущая вершина;
 * старт из всех вершин с маской 1<<u и dist=0; переход u→v: nmask=mask|(1<<v);
 * цель mask == (1<<n)-1; visited[mask][u] отсекает повторы; O(2^n*(n+m)).
 *
 * МИНИ-ПРИМЕР: [[1,2,3],[0],[0],[0]]: 1→0→2→0→3 → 4 (звезда).
 *   [[1],[0,2,4],[1,3,4],[2],[1,2]] → 4.
 * Сложность: O(2^n*(n+m)) время, O(2^n*n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Queue;

public class ShortestPathVisitingAllNodes {

    /**
     * BFS по (mask, u) со стартом из всех вершин.
     */
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        int full = (1 << n) - 1;
        boolean[][] visited = new boolean[1 << n][n];
        Queue<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int mask = 1 << i;
            visited[mask][i] = true;
            queue.offer(new int[]{mask, i, 0});
        }

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int mask = cur[0];
            int u = cur[1];
            int dist = cur[2];

            if (mask == full) {
                return dist;
            }

            for (int v : graph[u]) {
                int nmask = mask | (1 << v);
                if (!visited[nmask][v]) {
                    visited[nmask][v] = true;
                    queue.offer(new int[]{nmask, v, dist + 1});
                }
            }
        }

        return -1;
    }
}
