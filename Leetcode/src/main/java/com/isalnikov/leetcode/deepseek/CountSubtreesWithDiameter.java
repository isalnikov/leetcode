/**
 * LeetCode 1617 — Count Subtrees With Max Distance Between Cities (Hard).
 * https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [3,4,0], [1], [2,1] + 5600 случайных деревьев n<=8 против брутфорса.
 *
 * ЧТО: дерево n<=15; для d=1..n-1 число связных подмножеств с диаметром d.
 *
 * ПОЧЕМУ: 2^n подмножеств; связность BFS по маске; dist[u][v] попарные
 * расстояния дерева; диаметр=max; ans[d-1]++; O(2^n*n^2).
 *
 * МИНИ-ПРИМЕР: n=4 [[1,2],[2,3],[2,4]] → [3,4,0]; n=2 → [1];
 * n=3 цепочка → [2,1].
 * Сложность: O(2^n*n^2) время, O(n^2) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountSubtreesWithDiameter {

    /**
     * Перебор масок подмножеств + BFS-связность + диаметр по матрице расстояний.
     */
    public int[] countSubgraphsForEachDiameter(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            int u = e[0] - 1;
            int v = e[1] - 1;
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int[][] dist = new int[n][n];
        for (int s = 0; s < n; s++) {
            Arrays.fill(dist[s], -1);
            int[] queue = new int[n];
            int head = 0;
            int tail = 0;
            queue[tail++] = s;
            dist[s][s] = 0;
            while (head < tail) {
                int u = queue[head++];
                for (int v : graph.get(u)) {
                    if (dist[s][v] == -1) {
                        dist[s][v] = dist[s][u] + 1;
                        queue[tail++] = v;
                    }
                }
            }
        }

        int[] answer = new int[Math.max(0, n - 1)];
        int totalMasks = 1 << n;
        int[] queue = new int[n];
        for (int mask = 0; mask < totalMasks; mask++) {
            if (Integer.bitCount(mask) < 2) {
                continue;
            }

            int start = Integer.numberOfTrailingZeros(mask);
            int seen = 1 << start;
            int head = 0;
            int tail = 0;
            queue[tail++] = start;
            while (head < tail) {
                int u = queue[head++];
                for (int v : graph.get(u)) {
                    int bit = 1 << v;
                    if ((mask & bit) != 0 && (seen & bit) == 0) {
                        seen |= bit;
                        queue[tail++] = v;
                    }
                }
            }
            if (seen != mask) {
                continue;
            }

            int diameter = 0;
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0) {
                    continue;
                }
                for (int v = u + 1; v < n; v++) {
                    if ((mask & (1 << v)) != 0) {
                        diameter = Math.max(diameter, dist[u][v]);
                    }
                }
            }
            answer[diameter - 1]++;
        }
        return answer;
    }
}
