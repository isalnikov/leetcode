/**
 * LeetCode 310 — Minimum Height Trees (Medium).
 * https://leetcode.com/problems/minimum-height-trees/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class MinimumHeightTrees {

    /**
     * Задача: все корни дерева минимальной высоты (1 или 2).
     *
     * Инсайт (обрезка листьев / топосорт): послойно удаляем листья; когда
     * остаётся <=2 узлов — это центры (середина диаметра).
     *
     * Время O(n), память O(n).
     */
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 1) { List<Integer> r = new ArrayList<>(); r.add(0); return r; }
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] degree = new int[n];
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); degree[e[0]]++; degree[e[1]]++; }
        List<Integer> leaves = new ArrayList<>();
        for (int i = 0; i < n; i++) if (degree[i] == 1) leaves.add(i);
        int remaining = n;
        while (remaining > 2) {
            remaining -= leaves.size();
            List<Integer> newLeaves = new ArrayList<>();
            for (int leaf : leaves) for (int nb : adj.get(leaf)) if (--degree[nb] == 1) newLeaves.add(nb);
            leaves = newLeaves;
        }
        return leaves;
    }
}
