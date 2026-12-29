/**
 * LeetCode 1697 — Checking Existence of Edge Length Limited Paths (Hard).
 * https://leetcode.com/problems/checking-existence-of-edge-length-limited-paths/
 * Accepted (Java). Arbiter: выбран A (qwen4) — B (local-deepseek) упал с ошибкой
 * провайдера (AIGW temporary unavailable); примеры [false,true], [true,false] +
 * 5000 случайных графов против BFS-брутфорса.
 *
 * ЧТО: неориентированный граф с кратными рёбрами; запрос [p,q,limit]: есть ли
 * путь, где каждое ребро строго < limit; boolean[] в исходном порядке.
 *
 * ПОЧЕМУ: офлайн: сортируем рёбра по весу, запросы по limit с сохранением
 * индексов; DSU; добавляем рёбра с весом < limit (строго); ответ find(p)==find(q);
 * O((E+Q) log(E+Q)).
 *
 * МИНИ-ПРИМЕР: n=3, edges [[0,1,2],[1,2,4],[2,0,8],[1,0,16]],
 * queries [[0,1,2],[0,2,5]] → [false,true].
 * Сложность: O((E+Q) log(E+Q) + (E+Q) α(n)) время, O(n+E+Q) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class CheckingExistenceOfEdgeLengthLimitedPaths {

    private int[] parent;
    private int[] size;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return;
        if (size[ra] < size[rb]) {
            int t = ra;
            ra = rb;
            rb = t;
        }
        parent[rb] = ra;
        size[ra] += size[rb];
    }

    public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        Arrays.sort(edgeList, (x, y) -> Integer.compare(x[2], y[2]));
        int q = queries.length;
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) order[i] = i;
        Arrays.sort(order, (x, y) -> Integer.compare(queries[x][2], queries[y][2]));

        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] answer = new boolean[q];
        int e = 0;
        for (int idx : order) {
            int limit = queries[idx][2];
            while (e < edgeList.length && edgeList[e][2] < limit) {
                union(edgeList[e][0], edgeList[e][1]);
                e++;
            }
            answer[idx] = find(queries[idx][0]) == find(queries[idx][1]);
        }
        return answer;
    }
}
