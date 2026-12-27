/**
 * LeetCode 685 — Redundant Connection II (Hard).
 * https://leetcode.com/problems/redundant-connection-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 6000 случайных «дерево+ребро» против brute force — 0 расхождений.
 *
 * ЧТО: ориентированный граф (корневое дерево + 1 ребро); найти ребро,
 * удаление которого даёт корневое дерево (при нескольких — последнее).
 *
 * ПОЧЕМУ: 1) нет вершины с indegree==2 → лишнее ребро замыкает цикл: DSU
 * ловит его; 2) есть вершина v с indegree==2 → кандидаты cand1/cand2;
 * пробуем удалить cand2: без цикла → cand2, иначе cand1.
 *
 * КАК: DSU (path compression + rank); find(u)==find(v) → цикл.
 * Время O(n α(n)), память O(n).
 *
 * МИНИ-ПРИМЕР [[1,2],[1,3],[2,3]] → [2,3]; [[1,2],[2,3],[3,4],[4,1],[1,5]]
 *   → [4,1]; [[2,1],[3,1],[4,2],[1,4]] → [2,1].
 */
package com.isalnikov.leetcode.deepseek;

public class RedundantConnectionII {

    /**
     * Задача: ребро, удаление которого делает граф корневым деревом.
     */
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n = edges.length;
        int[] indegree = new int[n + 1];
        for (int[] e : edges) {
            indegree[e[1]]++;
        }

        int dup = -1;
        for (int i = 1; i <= n; i++) {
            if (indegree[i] == 2) {
                dup = i;
                break;
            }
        }

        if (dup == -1) {
            DSU dsu = new DSU(n);
            for (int[] e : edges) {
                if (dsu.find(e[0]) == dsu.find(e[1])) {
                    return new int[]{e[0], e[1]};
                }
                dsu.union(e[0], e[1]);
            }
        } else {
            int[] cand1 = null;
            int[] cand2 = null;
            for (int[] e : edges) {
                if (e[1] == dup) {
                    if (cand1 == null) cand1 = e;
                    else cand2 = e;
                }
            }

            DSU dsu = new DSU(n);
            for (int[] e : edges) {
                if (e == cand2) continue;
                if (dsu.find(e[0]) == dsu.find(e[1])) {
                    return new int[]{cand1[0], cand1[1]};
                }
                dsu.union(e[0], e[1]);
            }
            return new int[]{cand2[0], cand2[1]};
        }

        return new int[0];
    }

    private static class DSU {
        private final int[] parent;
        private final int[] rank;

        DSU(int n) {
            parent = new int[n + 1];
            rank = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) return;
            if (rank[ra] < rank[rb]) {
                int tmp = ra;
                ra = rb;
                rb = tmp;
            }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) rank[ra]++;
        }
    }
}
