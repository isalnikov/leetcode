/**
 * LeetCode 1627 — Graph Connectivity With Threshold (Hard).
 * https://leetcode.com/problems/graph-connectivity-with-threshold/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [false,false,true], [true,true,true], [false,false,false,false]
 * + 10 000 случайных тестов n<=30 против BFS по графу НОД.
 *
 * ЧТО: города 1..n<=1e4; ребро x-y при общем делителе z>threshold; запросы
 * [a,b] — связны ли; вернуть список bool.
 *
 * ПОЧЕМУ: для каждого z>threshold все кратные z попарно соединены; DSU
 * объединяет z с 2z,3z,...<=n; после этого компоненты = компоненты графа;
 * ответ find(a)==find(b); O(n log n + q α(n)).
 *
 * МИНИ-ПРИМЕР: n=6 thr=2 → [false,false,true]; thr=0 → все true;
 * n=5 thr=1 → все false.
 * Сложность: O(n log n + q α(n)) время, O(n+q) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class GraphConnectivityWithThreshold {

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] rank, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);
        if (rootA == rootB) return;
        if (rank[rootA] < rank[rootB]) parent[rootA] = rootB;
        else if (rank[rootA] > rank[rootB]) parent[rootB] = rootA;
        else { parent[rootB] = rootA; rank[rootA]++; }
    }

    /**
     * DSU по кратным делителям z > threshold.
     */
    public List<Boolean> areConnected(int n, int threshold, int[][] queries) {
        int[] parent = new int[n + 1];
        int[] rank = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;

        for (int z = Math.max(1, threshold + 1); z <= n; z++) {
            for (int m = 2 * z; m <= n; m += z) {
                union(parent, rank, z, m);
            }
        }

        List<Boolean> result = new ArrayList<>(queries.length);
        for (int[] query : queries) {
            result.add(find(parent, query[0]) == find(parent, query[1]));
        }
        return result;
    }
}
