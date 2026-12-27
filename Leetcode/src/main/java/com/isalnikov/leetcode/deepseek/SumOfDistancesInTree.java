/**
 * LeetCode 834 — Sum of Distances in Tree (Hard).
 * https://leetcode.com/problems/sum-of-distances-in-tree/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [8,12,6,10,10,10] и [0] + 2000 деревьев n<=8 против BFS-брутфорса.
 *
 * ЧТО: дерево n<=3*10^4; для каждой вершины i вернуть сумму расстояний до всех.
 *
 * ПОЧЕМУ: rerooting DP: один раз от корня 0 считаем subtree и ans[0] (сумма
 * глубин). При переходе u→v: subtree[v] вершин на 1 ближе, n-subtree[v] на 1
 * дальше → ans[v] = ans[u] + n - 2*subtree[v]. Итеративный обход (без рекурсии).
 *
 * МИНИ-ПРИМЕР: n=6, [[0,1],[0,2],[2,3],[2,4],[2,5]]: ans[0]=8; sub[1]=1,
 *   sub[2]=4; ans[1]=8+6-2=12; ans[2]=8+6-8=6; ans[3..5]=6+6-2=10 →
 *   [8,12,6,10,10,10].
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SumOfDistancesInTree {

    /**
     * Rerooting DP: post-order subtree sizes + pre-order пересчёт ответов.
     */
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        int[] order = new int[n];
        int head = 0;
        int tail = 0;
        order[tail++] = 0;

        while (head < tail) {
            int u = order[head++];
            for (int v : graph.get(u)) {
                if (v == parent[u]) {
                    continue;
                }
                parent[v] = u;
                order[tail++] = v;
            }
        }

        int[] subtree = new int[n];
        Arrays.fill(subtree, 1);
        int[] ans = new int[n];

        for (int i = n - 1; i > 0; i--) {
            int u = order[i];
            ans[0] += subtree[u];
            subtree[parent[u]] += subtree[u];
        }

        for (int i = 1; i < n; i++) {
            int u = order[i];
            ans[u] = ans[parent[u]] + n - 2 * subtree[u];
        }

        return ans;
    }
}
