/**
 * LeetCode 882 — Reachable Nodes In Subdivided Graph (Hard).
 * https://leetcode.com/problems/reachable-nodes-in-subdivided-graph/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 13, 23 + 3000 случайных тестов против развёрнутого BFS-брутфорса.
 *
 * ЧТО: рёбра [u,v,cnt] подразделены cnt новыми вершинами (путь = cnt+1 шагов);
 * из 0 за maxMoves шагов посчитать все достижимые вершины (исходные + вставленные).
 *
 * ПОЧЕМУ: Дейкстра по исходным вершинам с весом cnt+1; исходные достижимы при
 * dist<=maxMoves. Вставленные на ребре [u,v] достижимы с концов u и v:
 * a = max(0, min(cnt, maxMoves - dist[u])), b = max(0, min(cnt, maxMoves - dist[v]));
 * объединение = min(cnt, a + b) (коридоры могут пересечься). Сумма + исходные.
 *
 * МИНИ-ПРИМЕР: [[0,1,10],[0,2,1],[1,2,2]], maxMoves=6, n=3: dist=[0,5,2];
 *   исходных 3; вставленные: min(10,6+1)=7, min(1,6+4)=1, min(2,1+4)=2 →
 *   3+10=13.
 * Сложность: O((n+E) log n) время, O(n+E) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class ReachableNodesInSubdividedGraph {

    /**
     * Дейкстра по исходным вершинам + подсчёт вставленных по рёбрам.
     */
    @SuppressWarnings("unchecked")
    public int reachableNodes(int[][] edges, int maxMoves, int n) {
        List<int[]>[] g = new List[n];
        for (int i = 0; i < n; i++) g[i] = new ArrayList<>();
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            int w = e[2] + 1;
            g[u].add(new int[]{v, w});
            g[v].add(new int[]{u, w});
        }

        final long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[n];
        Arrays.fill(dist, INF);
        dist[0] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{0, 0});
        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int u = (int) cur[1];
            if (d > dist[u]) continue;
            for (int[] nb : g[u]) {
                int v = nb[0];
                long nd = d + nb[1];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pq.add(new long[]{nd, v});
                }
            }
        }

        long answer = 0;
        for (int i = 0; i < n; i++) {
            if (dist[i] <= maxMoves) answer++;
        }
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            long cnt = e[2];
            long a = dist[u] == INF ? 0 : Math.max(0, Math.min(cnt, maxMoves - dist[u]));
            long b = dist[v] == INF ? 0 : Math.max(0, Math.min(cnt, maxMoves - dist[v]));
            answer += Math.min(cnt, a + b);
        }
        return (int) answer;
    }
}
