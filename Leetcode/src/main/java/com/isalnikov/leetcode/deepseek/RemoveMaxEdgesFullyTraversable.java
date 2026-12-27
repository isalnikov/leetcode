/**
 * LeetCode 1579 — Remove Max Number of Edges to Keep Graph Fully Traversable (Hard).
 * https://leetcode.com/problems/remove-max-number-of-edges-to-keep-graph-fully-traversable/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2, 1, -1 + 7000 случайных тестов n<=4, m<=8 против перебора подмножеств.
 *
 * ЧТО: n вершин; рёбра типов 1 (Алиса), 2 (Боб), 3 (оба); максимум удаляемых,
 * чтобы оба графа оставались связными; -1 если невозможно.
 *
 * ПОЧЕМУ: две DSU; type=3 первыми (универсальнее): если объединило хотя бы
 * одну DSU — оставляем; затем 1 в DSU Алисы, 2 в DSU Боба; не объединившие
 * удаляемы; проверка components==1; ответ m-kept; O(m α(n)).
 *
 * МИНИ-ПРИМЕР: n=4, [[3,1,2],[3,2,3],[1,1,3],[1,2,4],[1,1,2],[2,3,4]] → 2;
 * n=3 цикл type3 → 1; n=3 [[1,1,2],[2,2,3]] → -1.
 * Сложность: O(m α(n)) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class RemoveMaxEdgesFullyTraversable {

    static class DSU {
        int[] parent, size;
        int components;

        DSU(int n) {
            parent = new int[n + 1];
            size = new int[n + 1];
            components = n;
            for (int i = 1; i <= n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        boolean union(int a, int b) {
            a = find(a);
            b = find(b);
            if (a == b) return false;
            if (size[a] < size[b]) {
                int tmp = a;
                a = b;
                b = tmp;
            }
            parent[b] = a;
            size[a] += size[b];
            components--;
            return true;
        }
    }

    /**
     * Две DSU + жадный Крускал по типам рёбер (3 → 1/2).
     */
    public int maxNumEdgesToRemove(int n, int[][] edges) {
        DSU alice = new DSU(n);
        DSU bob = new DSU(n);
        int kept = 0;

        for (int[] e : edges) {
            if (e[0] == 3) {
                boolean mergedAlice = alice.union(e[1], e[2]);
                boolean mergedBob = bob.union(e[1], e[2]);
                if (mergedAlice || mergedBob) kept++;
            }
        }

        for (int[] e : edges) {
            if (e[0] == 1) {
                if (alice.union(e[1], e[2])) kept++;
            } else if (e[0] == 2) {
                if (bob.union(e[1], e[2])) kept++;
            }
        }

        if (alice.components != 1 || bob.components != 1) return -1;
        return edges.length - kept;
    }
}
