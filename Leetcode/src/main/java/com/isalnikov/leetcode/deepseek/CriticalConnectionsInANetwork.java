/**
 * LeetCode 1192 — Critical Connections in a Network (Hard).
 * https://leetcode.com/problems/critical-connections-in-a-network/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [[1,3]], [[0,1]] + 3000 случайных графов против brute-force,
 * стресс цепочка 1e5 (99999 мостов) и цикл 1e5 (0).
 *
 * ЧТО: неориентированный граф n<=1e5, m<=2e5; вернуть все мосты.
 *
 * ПОЧЕМУ: Тарджан: tin[v], low[v]; ребро (p,v) — мост ⇔ low[v] > tin[p];
 * пропускаем ребро к родителю по id (параллельные рёбра!). Итеративный DFS
 * (стек фреймов), чтобы n=1e5 не переполнил стек.
 *
 * МИНИ-ПРИМЕР: n=4, [[0,1],[1,2],[2,0],[1,3]]: цикл 0-1-2-0 (low=0),
 *   из 1 в 3: low[3]=3 > tin[1]=1 → мост [1,3].
 * Сложность: O(n+m) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CriticalConnectionsInANetwork {

    /**
     * Итеративный Тарджан: мосты через tin/low с пропуском parent edge по id.
     */
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int m = connections.size();
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] to = new int[2 * m];
        int[] next = new int[2 * m];
        int ptr = 0;
        for (int i = 0; i < m; i++) {
            int a = connections.get(i).get(0);
            int b = connections.get(i).get(1);
            to[ptr] = b;
            next[ptr] = head[a];
            head[a] = ptr++;
            to[ptr] = a;
            next[ptr] = head[b];
            head[b] = ptr++;
        }

        int[] tin = new int[n];
        int[] low = new int[n];
        int[] parentEdge = new int[n];
        int[] iter = new int[n];
        Arrays.fill(tin, -1);
        Arrays.fill(parentEdge, -1);

        int timer = 0;
        int[] stack = new int[n];
        int top = 0;
        List<List<Integer>> bridges = new ArrayList<>();

        for (int root = 0; root < n; root++) {
            if (tin[root] != -1) continue;
            tin[root] = low[root] = timer++;
            iter[root] = head[root];
            stack[top++] = root;

            while (top > 0) {
                int v = stack[top - 1];
                int e = iter[v];
                if (e == -1) {
                    top--;
                    int pe = parentEdge[v];
                    if (pe != -1) {
                        int p = stack[top - 1];
                        if (low[v] > tin[p]) {
                            bridges.add(Arrays.asList(p, v));
                        }
                        if (low[v] < low[p]) low[p] = low[v];
                    }
                    continue;
                }

                iter[v] = next[e];
                int u = to[e];
                int id = e >> 1;
                if (id == parentEdge[v]) continue;

                if (tin[u] == -1) {
                    parentEdge[u] = id;
                    tin[u] = low[u] = timer++;
                    iter[u] = head[u];
                    stack[top++] = u;
                } else if (tin[u] < low[v]) {
                    low[v] = tin[u];
                }
            }
        }
        return bridges;
    }
}
