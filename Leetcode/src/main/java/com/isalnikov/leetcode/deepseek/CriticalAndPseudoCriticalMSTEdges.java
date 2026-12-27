/**
 * LeetCode 1489 — Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree (Hard).
 * https://leetcode.com/problems/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [[0,1],[2,3,4,5]] и [[],[0,1,2,3]] + 6000 случайных графов против перебора.
 *
 * ЧТО: связный граф n<=100, m<=200; критические рёбра (во всех MST) и
 * псевдокритические (в некоторых MST, но не во всех).
 *
 * ПОЧЕМУ: Краскал + DSU; mstWeight(skip,force); base; critical если без ребра
 * вес > base; иначе pseudo если с принудительным включением вес == base;
 * O(m^2 α(n)+m log m).
 *
 * МИНИ-ПРИМЕР: пример 1 → [[0,1],[2,3,4,5]]; квадрат веса 1 → [[],[0,1,2,3]].
 * Сложность: O(m^2 α(n)+m log m) время, O(n+m) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class CriticalAndPseudoCriticalMSTEdges {

    /**
     * Kruskal; каждое ребро проверяется удалением и принудительным включением.
     */
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        int m = edges.length;
        int[][] sortedEdges = new int[m][4];
        for (int i = 0; i < m; i++) {
            sortedEdges[i][0] = edges[i][0];
            sortedEdges[i][1] = edges[i][1];
            sortedEdges[i][2] = edges[i][2];
            sortedEdges[i][3] = i;
        }
        Arrays.sort(sortedEdges, Comparator.comparingInt(a -> a[2]));

        long base = mstWeight(n, sortedEdges, -1, -1);
        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudoCritical = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int originalIndex = sortedEdges[i][3];
            if (mstWeight(n, sortedEdges, i, -1) > base) {
                critical.add(originalIndex);
            } else if (mstWeight(n, sortedEdges, -1, i) == base) {
                pseudoCritical.add(originalIndex);
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        result.add(critical);
        result.add(pseudoCritical);
        return result;
    }

    private long mstWeight(int n, int[][] sortedEdges, int skip, int force) {
        final long INF = Long.MAX_VALUE / 4;
        DSU dsu = new DSU(n);
        long total = 0;
        int used = 0;

        if (force != -1) {
            int[] edge = sortedEdges[force];
            dsu.union(edge[0], edge[1]);
            total += edge[2];
            used++;
        }

        for (int i = 0; i < sortedEdges.length; i++) {
            if (i == skip || i == force) {
                continue;
            }
            int[] edge = sortedEdges[i];
            if (dsu.union(edge[0], edge[1])) {
                total += edge[2];
                used++;
                if (used == n - 1) {
                    break;
                }
            }
        }

        return used == n - 1 ? total : INF;
    }

    private static class DSU {
        private final int[] parent;
        private final int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            while (x != parent[x]) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        boolean union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return false;
            }
            if (size[ra] < size[rb]) {
                int tmp = ra;
                ra = rb;
                rb = tmp;
            }
            parent[rb] = ra;
            size[ra] += size[rb];
            return true;
        }
    }
}
