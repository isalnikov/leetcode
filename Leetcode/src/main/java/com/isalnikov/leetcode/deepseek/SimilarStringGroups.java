/**
 * LeetCode 839 — Similar String Groups (Hard).
 * https://leetcode.com/problems/similar-string-groups/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2 и 1 + 5000 случайных малых тестов против BFS.
 *
 * ЧТО: строки похожи, если равны или одна получается из другой обменом двух
 * позиций; группа — компонента связности; вернуть число групп.
 *
 * ПОЧЕМУ: похожесть нетранзитивна → граф + DSU. Проверка похожести: 0 отличий
 * (равны) или ровно 2 отличия с взаимной перестановкой символов.
 *
 * МИНИ-ПРИМЕР: ["tars","rats","arts","star"]: tars~rats (0↔2), rats~arts
 *   (0↔1), star отдельно → 2 компоненты. ["omv","ovm"] → 1.
 * Сложность: O(n^2 * L) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class SimilarStringGroups {

    /**
     * DSU по всем парам похожих строк.
     */
    public int numSimilarGroups(String[] strs) {
        int n = strs.length;
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (similar(strs[i], strs[j])) {
                    union(parent, size, i, j);
                }
            }
        }

        int roots = 0;
        for (int i = 0; i < n; i++) {
            if (find(parent, i) == i) {
                roots++;
            }
        }
        return roots;
    }

    private boolean similar(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        if (a.equals(b)) {
            return true;
        }

        int first = -1;
        int second = -1;
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                diff++;
                if (diff == 1) {
                    first = i;
                } else if (diff == 2) {
                    second = i;
                } else {
                    return false;
                }
            }
        }

        return diff == 2
                && a.charAt(first) == b.charAt(second)
                && a.charAt(second) == b.charAt(first);
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] size, int a, int b) {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if (ra == rb) {
            return;
        }
        if (size[ra] < size[rb]) {
            int temp = ra;
            ra = rb;
            rb = temp;
        }
        parent[rb] = ra;
        size[ra] += size[rb];
    }
}
