/**
 * LeetCode 1483 — Kth Ancestor of a Tree Node (Hard).
 * https://leetcode.com/problems/kth-ancestor-of-a-tree-node/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример (3,1)→1, (5,2)→0, (6,3)→-1 + 20 000 запросов против brute-force.
 *
 * ЧТО: дерево n<=5e4, parent[]; k-й предок узла или -1.
 *
 * ПОЧЕМУ: binary lifting up[j][i] — 2^j-й предок; up[0]=parent;
 * up[j][i] = up[j-1][up[j-1][i]]; запрос по битам k; O(n log n) построение,
 * O(log n) запрос.
 *
 * МИНИ-ПРИМЕР: n=7, parent=[-1,0,0,1,1,2,2]: (3,1)→1, (5,2)→0,
 * (6,3)→-1.
 * Сложность: O(n log n) память/построение, O(log n) запрос.
 */
package com.isalnikov.leetcode.deepseek;

public class TreeAncestorLC1483 {

    private final int LOG;
    private final int[][] up;

    public TreeAncestorLC1483(int n, int[] parent) {
        int log = 0;
        while ((1 << log) <= n) {
            log++;
        }
        LOG = log;
        up = new int[LOG][n];
        for (int i = 0; i < n; i++) {
            up[0][i] = parent[i];
        }
        for (int j = 1; j < LOG; j++) {
            for (int i = 0; i < n; i++) {
                int mid = up[j - 1][i];
                up[j][i] = (mid == -1) ? -1 : up[j - 1][mid];
            }
        }
    }

    public int getKthAncestor(int node, int k) {
        for (int j = 0; j < LOG; j++) {
            if (node == -1) {
                return -1;
            }
            if ((k & (1 << j)) != 0) {
                node = up[j][node];
            }
        }
        return node;
    }
}
